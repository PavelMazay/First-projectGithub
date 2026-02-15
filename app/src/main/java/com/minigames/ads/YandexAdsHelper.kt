package com.minigames.ads

import android.content.Context
import android.util.Log
import com.yandex.mobile.ads.common.MobileAds

private const val TAG = "MinigamesAds"

/**
 * Инициализация Yandex Mobile Ads SDK.
 * Вызвать в Application.onCreate().
 */
fun initYandexAds(context: Context) {
    Log.d(TAG, "[Init] Запуск инициализации Yandex Mobile Ads SDK")
    MobileAds.initialize(context) {
        Log.d(TAG, "[Init] Yandex Mobile Ads SDK инициализирован успешно")
    }
}
