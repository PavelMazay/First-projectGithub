package com.minigames

import android.app.Application
import com.minigames.ads.initYandexAds

class MiniGamesApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initYandexAds(this)
    }
}
