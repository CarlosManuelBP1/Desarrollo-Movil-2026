package com.universidad.ciclodevidademo

import android.app.Application
import android.util.Log

class MiApp : Application() {

    companion object {
        private const val TAG = "MiApp"
    }

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "onCreate - PROCESO INICIADO (Cold Start). HashCode Application: ${this.hashCode()}")
    }
}
