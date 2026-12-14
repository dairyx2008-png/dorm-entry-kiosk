package com.example.dorm.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("dorm-entry-kiosk", "engine ready=$ok ($message)") }
    }
}
