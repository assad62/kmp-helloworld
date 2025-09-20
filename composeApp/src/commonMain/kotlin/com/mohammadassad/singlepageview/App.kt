package com.mohammadassad.singlepageview

// Add Voyager imports
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import cafe.adriel.voyager.navigator.CurrentScreen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import singlepageview.composeapp.generated.resources.Res
import singlepageview.composeapp.generated.resources.compose_multiplatform
import com.mohammadassad.singlepageview.presentation.viewmodel.DetailViewModel
import com.mohammadassad.singlepageview.data.api.CatApiService
import com.mohammadassad.singlepageview.data.repository.CatRepository
import io.ktor.http.Url

// ---- Entry point wraps a Voyager Navigator ----
@OptIn(ExperimentalAnimationApi::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        Navigator(MainScreen) {
            CurrentScreen()
        }
    }
}





// ---- Main screen: reads battery %, displays it, and navigates ----
object MainScreen : Screen {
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

// ---- Detail screen: receives argument and displays it ----
data class DetailScreen(val batteryPct: Int?) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val viewModel = remember { 
            DetailViewModel(CatRepository(CatApiService()))
        }
        
        // Load cat image when screen is first displayed
        LaunchedEffect(Unit) {
            println("DetailScreen: Starting to load cat image...")
            viewModel.loadRandomCatImage()
        }
        
        Column(
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Detail Screen", style = MaterialTheme.typography.headlineMedium)
            Text("Battery: ${batteryPct?.let { "$it%" } ?: "Unavailable"}")
            
            // Cat Image Section
            Text("Random Cat Image", style = MaterialTheme.typography.titleMedium)
            
            when {
                viewModel.isLoading -> {
                    CircularProgressIndicator()
                }
                viewModel.errorMessage != null -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Error: ${viewModel.errorMessage}",
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Showing fallback image:", style = MaterialTheme.typography.bodyMedium)
                        // Fallback image when API fails
                        CatImageCard("https://cdn2.thecatapi.com/images/pmhGxB9-m.jpg")
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Fallback Image", style = MaterialTheme.typography.bodyMedium)
                    }
                }
                viewModel.catImage != null -> {
                    // Display the actual cat image using Kamel
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Display the actual cat image using the URL from the API response
                            CatImageCard(viewModel.catImage!!.url)
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Text(
                                text = "ID: ${viewModel.catImage!!.id}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = "Size: ${viewModel.catImage!!.width}x${viewModel.catImage!!.height}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
                else -> {
                    Text("No image data available")
                }
            }
            
            Button(onClick = { viewModel.refreshCatImage() }) {
                Text("Load New Cat")
            }

            Button(onClick = { navigator.pop() }) {
                Text("Back")
            }
        }
    }
}

// ---- Small composable for displaying battery text ----
@Composable
fun BatteryText(pct: Int?) {
    Text(text = "Battery: ${pct?.let { "$it%" } ?: "—"}")
}


@Composable
fun CatImageCard(imageUrl: String) {
    val resource = asyncPainterResource(imageUrl)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        KamelImage(
            resource = resource,                    // <- pass the Resource<Painter> (no braces)
            contentDescription = "A cat",
            onLoading = { CircularProgressIndicator() },
            onFailure = { Text("Failed to load 🐾") },
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
    }
}


@Composable
fun NetworkSmokeTest() {
    KamelImage(
        resource = asyncPainterResource("https://cataas.com/cat"), // very simple endpoint
        contentDescription = null,
        onFailure = { e -> Text("Smoke test failed: ${e.message}") },
        onLoading = { CircularProgressIndicator() },
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp),
        contentScale = ContentScale.Crop
    )
}
