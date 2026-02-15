package com.minigames.ads

import android.app.Activity
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.yandex.mobile.ads.common.AdRequestError
import com.yandex.mobile.ads.common.AdRequestConfiguration
import com.yandex.mobile.ads.rewarded.RewardedAd
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener
import com.yandex.mobile.ads.rewarded.RewardedAdLoadListener
import com.yandex.mobile.ads.rewarded.RewardedAdLoader

private const val TAG = "MinigamesAds"
private val mainHandler = Handler(Looper.getMainLooper())

/**
 * Вознаграждаемая видеореклама Yandex Mobile Ads.
 * Показывать каждые 3 вопроса в викторине и в других точках по желанию.
 * По закрытии вызывается onClosed() и продолжается сценарий.
 */
fun loadAndShowRewardedVideo(activity: Activity?, onClosed: () -> Unit) {
    Log.d(TAG, "[Rewarded] loadAndShowRewardedVideo вызван, activity=${activity != null}")
    if (activity == null) {
        Log.w(TAG, "[Rewarded] activity == null, вызываем onClosed без показа")
        onClosed()
        return
    }
    RewardedAdHolder.loadAndShow(activity, onClosed)
}

/**
 * Предзагрузка вознаграждаемой видеорекламы. Вызывать при входе в викторину,
 * чтобы к 3-му вопросу реклама уже была загружена.
 */
fun preloadRewardedVideo(context: Context) {
    Log.d(TAG, "[Rewarded] preloadRewardedVideo")
    RewardedAdHolder.preload(context.applicationContext)
}

private object RewardedAdHolder {
    private var loader: RewardedAdLoader? = null
    private var ad: RewardedAd? = null
    private var pending: Pair<Activity, () -> Unit>? = null

    fun preload(appContext: Context) {
        if (ad != null) return
        if (loader == null) {
            loader = RewardedAdLoader(appContext).apply {
                setAdLoadListener(object : RewardedAdLoadListener {
                    override fun onAdLoaded(rewardedAd: RewardedAd) {
                        mainHandler.post {
                            ad = rewardedAd
                            Log.d(TAG, "[Rewarded] onAdLoaded (preload) — реклама загружена")
                            pending?.let { (act, closed) ->
                                showAd(act, closed)
                                pending = null
                            }
                        }
                    }

                    override fun onAdFailedToLoad(adRequestError: AdRequestError) {
                        mainHandler.post {
                            Log.e(TAG, "[Rewarded] onAdFailedToLoad: code=${adRequestError.code}")
                            pending?.second?.invoke()
                            pending = null
                        }
                    }
                })
            }
        }
        loader?.loadAd(
            AdRequestConfiguration.Builder(AdUnits.REWARDED_VIDEO_BLOCK_ID).build()
        )
    }

    fun loadAndShow(activity: Activity, onClosed: () -> Unit) {
        if (ad != null) {
            Log.d(TAG, "[Rewarded] Реклама уже загружена, показываем")
            showAd(activity, onClosed)
            return
        }
        Log.d(TAG, "[Rewarded] Запрос загрузки вознаграждаемой рекламы, blockId=${AdUnits.REWARDED_VIDEO_BLOCK_ID}")
        pending = activity to onClosed
        if (loader == null) {
            loader = RewardedAdLoader(activity.applicationContext).apply {
                setAdLoadListener(object : RewardedAdLoadListener {
                    override fun onAdLoaded(rewardedAd: RewardedAd) {
                        mainHandler.post {
                            Log.d(TAG, "[Rewarded] onAdLoaded — реклама загружена")
                            ad = rewardedAd
                            pending?.let { (act, closed) ->
                                Log.d(TAG, "[Rewarded] Показ загруженной рекламы")
                                showAd(act, closed)
                                pending = null
                            }
                        }
                    }

                    override fun onAdFailedToLoad(adRequestError: AdRequestError) {
                        mainHandler.post {
                            Log.e(TAG, "[Rewarded] onAdFailedToLoad: code=${adRequestError.code}, " +
                                "description=${adRequestError.description}")
                            pending?.second?.invoke()
                            pending = null
                        }
                    }
                })
            }
        }
        loader?.loadAd(
            AdRequestConfiguration.Builder(AdUnits.REWARDED_VIDEO_BLOCK_ID).build()
        )
    }

    private fun showAd(activity: Activity, onClosed: () -> Unit) {
        val currentAd = ad ?: run {
            Log.w(TAG, "[Rewarded] showAd: объявление отсутствует, вызываем onClosed")
            onClosed()
            return
        }
        ad = null
        Log.d(TAG, "[Rewarded] Установка listener и вызов show()")
        currentAd.setAdEventListener(object : RewardedAdEventListener {
            override fun onAdShown() {
                Log.d(TAG, "[Rewarded] onAdShown — реклама отображена")
            }
            override fun onAdFailedToShow(adError: com.yandex.mobile.ads.common.AdError) {
                Log.e(TAG, "[Rewarded] onAdFailedToShow: ${adError.description}, вызываем onClosed")
                onClosed()
            }
            override fun onAdDismissed() {
                Log.d(TAG, "[Rewarded] onAdDismissed — реклама закрыта, вызываем onClosed")
                currentAd.setAdEventListener(null)
                onClosed()
            }
            override fun onAdClicked() {
                Log.d(TAG, "[Rewarded] onAdClicked")
            }
            override fun onAdImpression(impressionData: com.yandex.mobile.ads.common.ImpressionData?) {
                Log.d(TAG, "[Rewarded] onAdImpression")
            }
            override fun onRewarded(reward: com.yandex.mobile.ads.rewarded.Reward) {
                Log.d(TAG, "[Rewarded] onRewarded — награда получена: amount=${reward.amount}, type=${reward.type}")
            }
        })
        currentAd.show(activity)
    }
}
