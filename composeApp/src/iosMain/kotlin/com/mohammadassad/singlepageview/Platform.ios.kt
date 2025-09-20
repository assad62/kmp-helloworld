package com.mohammadassad.singlepageview

import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
    override suspend fun batteryPercent(): Int? {
        val device = UIDevice.currentDevice
        val original = device.batteryMonitoringEnabled
        device.batteryMonitoringEnabled = true
        // batteryLevel: -1.0 if unavailable, else 0.0..1.0
        val level = device.batteryLevel
        // (Optional) restore original flag to avoid leaving monitoring on forever
        //device.batteryMonitoringEnabled = original
        return if (level >= 0.0) (level * 100.0).toInt() else null
    }
}

actual fun getPlatform(): Platform = IOSPlatform()