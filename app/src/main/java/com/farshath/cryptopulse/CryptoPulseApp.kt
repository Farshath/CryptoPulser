package com.farshath.cryptopulse

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class CryptoPulseApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // BuildConfig will be generated after a successful build
        // Timber.plant(Timber.DebugTree())
    }
}
