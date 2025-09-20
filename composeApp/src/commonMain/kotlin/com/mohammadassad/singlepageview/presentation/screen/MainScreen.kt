package com.mohammadassad.singlepageview.presentation.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.mohammadassad.singlepageview.CommonFeatures
import com.mohammadassad.singlepageview.getPlatform
import com.mohammadassad.singlepageview.presentation.component.BatteryText
import com.mohammadassad.singlepageview.presentation.component.NetworkSmokeTest
import org.jetbrains.compose.resources.painterResource
import singlepageview.composeapp.generated.resources.Res
import singlepageview.composeapp.generated.resources.compose_multiplatform

object MainScreen : Screen {
    @OptIn(ExperimentalAnimationApi::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        var showContent by remember { mutableStateOf(false) }
        var batteryPct by remember { mutableStateOf<Int?>(null) }

        // Load battery once
        LaunchedEffect(Unit) {
            batteryPct = getPlatform().batteryPercent()
        }

        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            NetworkSmokeTest()
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }

            AnimatedVisibility(showContent) {
                val greet = remember { CommonFeatures().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Compose: $greet")
                }
            }

            // Show battery locally
            BatteryText(batteryPct)

            // Navigate to next page, passing the current battery value
            Button(onClick = {
                navigator.push(DetailScreen(batteryPct = batteryPct))
            }) {
                Text("Go to next Page")
            }
        }
    }
}
