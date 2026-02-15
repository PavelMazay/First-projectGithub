package com.minigames.ads

import android.app.Activity
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.yandex.mobile.ads.common.AdRequestError
import com.yandex.mobile.ads.common.AdRequestConfiguration
import com.yandex.mobile.ads.interstitial.InterstitialAd
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener
import com.yandex.mobile.ads.interstitial.InterstitialAdLoadListener
import com.yandex.mobile.ads.interstitial.InterstitialAdLoader

private const val TAG = "MinigamesAds"
private val mainHandler = Handler(Looper.getMainLooper())

/**
 * Полноэкранная реклама Yandex Mobile Ads.
 * Показывать при выходе с экрана результата (На главную / Играть снова).
 * По закрытии вызывается onClosed() и выполняется переход.
 */
fun loadAndShowInterstitial(activity: Activity?, onClosed: () -> Unit) {
    Log.d(TAG, "[Interstitial] loadAndShowInterstitial вызван, activity=${activity != null}")
    if (activity == null) {
        Log.w(TAG, "[Interstitial] activity == null, вызываем onClosed без показа")
        onClosed()
        return
    }
    InterstitialAdHolder.loadAndShow(activity, onClosed)
}

/**
 * Предзагрузка полноэкранной рекламы. Вызывать при открытии экрана результата,
 * чтобы к моменту нажатия кнопки реклама уже была загружена.
 */
fun preloadInterstitial(context: Context) {
    Log.d(TAG, "[Interstitial] preloadInterstitial")
    InterstitialAdHolder.preload(context.applicationContext)
}

private object InterstitialAdHolder {
    private var loader: InterstitialAdLoader? = null
    private var ad: InterstitialAd? = null
    private var pending: Pair<Activity, () -> Unit>? = null

    fun preload(appContext: Context) {
        if (ad != null) {
            Log.d(TAG, "[Interstitial] preload: реклама уже загружена")
            return
        }
        if (loader == null) {
            loader = InterstitialAdLoader(appContext).apply {
                setAdLoadListener(object : InterstitialAdLoadListener {
                    override fun onAdLoaded(interstitialAd: InterstitialAd) {
                        mainHandler.post {
                            Log.d(TAG, "[Interstitial] onAdLoaded (preload) — реклама загружена")
                            ad = interstitialAd
                            pending?.let { (act, closed) ->
                                Log.d(TAG, "[Interstitial] Показ загруженной рекламы")
                                showAd(act, closed)
                                pending = null
                            }
                        }
                    }

                    override fun onAdFailedToLoad(adRequestError: AdRequestError) {
                        mainHandler.post {
                            Log.e(TAG, "[Interstitial] onAdFailedToLoad: code=${adRequestError.code}, " +
                                "description=${adRequestError.description}")
                            pending?.second?.invoke()
                            pending = null
                        }
                    }
                })
            }
        }
        loader?.loadAd(
            AdRequestConfiguration.Builder(AdUnits.FULLSCREEN_BLOCK_ID).build()
        )
    }

    fun loadAndShow(activity: Activity, onClosed: () -> Unit) {
        if (ad != null) {
            Log.d(TAG, "[Interstitial] Реклама уже загружена, показываем")
            showAd(activity, onClosed)
            return
        }
        Log.d(TAG, "[Interstitial] Запрос загрузки полноэкранной рекламы, blockId=${AdUnits.FULLSCREEN_BLOCK_ID}")
        pending = activity to onClosed
        if (loader == null) {
            loader = InterstitialAdLoader(activity.applicationContext).apply {
                setAdLoadListener(object : InterstitialAdLoadListener {
                    override fun onAdLoaded(interstitialAd: InterstitialAd) {
                        mainHandler.post {
                            Log.d(TAG, "[Interstitial] onAdLoaded — реклама загружена")
                            ad = interstitialAd
                            pending?.let { (act, closed) ->
                                Log.d(TAG, "[Interstitial] Показ загруженной рекламы")
                                showAd(act, closed)
                                pending = null
                            }
                        }
                    }

                    override fun onAdFailedToLoad(adRequestError: AdRequestError) {
                        mainHandler.post {
                            Log.e(TAG, "[Interstitial] onAdFailedToLoad: code=${adRequestError.code}, " +
                                "description=${adRequestError.description}")
                            pending?.second?.invoke()
                            pending = null
                        }
                    }
                })
            }
        }
        loader?.loadAd(
            AdRequestConfiguration.Builder(AdUnits.FULLSCREEN_BLOCK_ID).build()
        )
    }

    private fun showAd(activity: Activity, onClosed: () -> Unit) {
        val currentAd = ad ?: run {
            Log.w(TAG, "[Interstitial] showAd: объявление отсутствует, вызываем onClosed")
            onClosed()
            return
        }
        ad = null
        Log.d(TAG, "[Interstitial] Установка listener и вызов show()")
        currentAd.setAdEventListener(object : InterstitialAdEventListener {
            override fun onAdShown() {
                Log.d(TAG, "[Interstitial] onAdShown — реклама отображена")
            }
            override fun onAdFailedToShow(adError: com.yandex.mobile.ads.common.AdError) {
                Log.e(TAG, "[Interstitial] onAdFailedToShow: ${adError.description}, вызываем onClosed")
                onClosed()
            }
            override fun onAdDismissed() {
                Log.d(TAG, "[Interstitial] onAdDismissed — реклама закрыта, вызываем onClosed")
                currentAd.setAdEventListener(null)
                onClosed()
            }
            override fun onAdClicked() {
                Log.d(TAG, "[Interstitial] onAdClicked")
            }
            override fun onAdImpression(impressionData: com.yandex.mobile.ads.common.ImpressionData?) {
                Log.d(TAG, "[Interstitial] onAdImpression")
            }
        })
        currentAd.show(activity)
    }
}
