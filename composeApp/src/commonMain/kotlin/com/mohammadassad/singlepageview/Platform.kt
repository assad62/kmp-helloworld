package com.mohammadassad.singlepageview

interface Platform {
    val name: String
    suspend fun batteryPercent(): Int?
}

expect fun getPlatform(): Platform