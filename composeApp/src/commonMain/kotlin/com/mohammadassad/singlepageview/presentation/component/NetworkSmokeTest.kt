package com.mohammadassad.singlepageview.presentation.component

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource

@Composable
fun NetworkSmokeTest() {
    KamelImage(
        resource = { asyncPainterResource("https://cataas.com/cat") }, // very simple endpoint
        contentDescription = null,
        onFailure = { e -> Text("Smoke test failed: ${e.message}") },
        onLoading = { CircularProgressIndicator() },
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp),
        contentScale = ContentScale.Crop
    )
}
