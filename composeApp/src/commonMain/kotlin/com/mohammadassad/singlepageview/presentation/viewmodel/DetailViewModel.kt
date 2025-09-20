package com.mohammadassad.singlepageview.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohammadassad.singlepageview.data.model.CatImage
import com.mohammadassad.singlepageview.data.repository.CatRepository
import kotlinx.coroutines.launch

class DetailViewModel(
    private val catRepository: CatRepository
) : ViewModel() {
    
    var catImage by mutableStateOf<CatImage?>(null)
        private set
    
    var isLoading by mutableStateOf(false)
        private set
    
    var errorMessage by mutableStateOf<String?>(null)
        private set
    
    fun loadRandomCatImage() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            println("DetailViewModel: Starting API call...")
            
            catRepository.getRandomCatImage()
                .onSuccess { image ->
                    println("DetailViewModel: API call successful, image: $image")
                    catImage = image
                }
                .onFailure { error ->
                    println("DetailViewModel: API call failed: ${error.message}")
                    errorMessage = error.message ?: "Failed to load cat image"
                }
            
            isLoading = false
        }
    }
    
    fun refreshCatImage() {
        loadRandomCatImage()
    }
}
