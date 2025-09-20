package com.mohammadassad.singlepageview.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.mohammadassad.singlepageview.presentation.component.CatImageCard
import com.mohammadassad.singlepageview.presentation.viewmodel.DetailViewModel

data class DetailScreen(val batteryPct: Int?) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val viewModel = remember { 
            DetailViewModel()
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
