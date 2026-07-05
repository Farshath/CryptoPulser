package com.farshath.cryptopulse

import android.app.Application
import com.google.firebase.FirebaseApp
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class CryptoPulseApp : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // Firebase initialization
        try {
            FirebaseApp.initializeApp(this)
        } catch (e: Exception) {
            // Log if initialization fails (e.g. missing google-services.json)
        }

        // Timber initialization
        Timber.plant(Timber.DebugTree())
    }
}
