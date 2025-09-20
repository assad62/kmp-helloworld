package com.mohammadassad.singlepageview.presentation.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BatteryText(pct: Int?) {
    Text(text = "Battery: ${pct?.let { "$it%" } ?: "—"}")
}
