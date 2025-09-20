package com.mohammadassad.singlepageview

import androidx.compose.ui.window.ComposeUIViewController
import com.mohammadassad.singlepageview.di.initKoin

fun MainViewController() = ComposeUIViewController { 
    initKoin()
    App() 
}