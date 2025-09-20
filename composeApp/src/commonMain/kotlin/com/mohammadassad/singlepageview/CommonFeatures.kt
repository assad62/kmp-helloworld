package com.mohammadassad.singlepageview

class CommonFeatures {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }

    suspend fun readBattery(): String {
        val platform = getPlatform()
        val pct = platform.batteryPercent()
        return if (pct != null) "${platform.name} battery: $pct%" else "${platform.name} battery: unavailable"
    }

}