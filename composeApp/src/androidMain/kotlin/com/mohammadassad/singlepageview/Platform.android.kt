package com.mohammadassad.singlepageview

import android.content.Context
import android.os.BatteryManager
import android.os.Build

class AndroidPlatform(private val context: Context) : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"

    override suspend fun batteryPercent(): Int? {
        // API 21+: fast path via BatteryManager
        val bm = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        val pctApi21 = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
        if (pctApi21 in 0..100)
            return pctApi21

        return 0

    }
}

// Provide a way to supply Context from your Android app (e.g., in Application.onCreate)
private lateinit var appContext: Context

fun initAndroidPlatform(context: Context) {
    appContext = context.applicationContext
}

actual fun getPlatform(): Platform = AndroidPlatform(appContext)