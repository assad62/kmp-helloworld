package com.mohammadassad.singlepageview.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohammadassad.singlepageview.domain.model.CatImage
import com.mohammadassad.singlepageview.domain.usecase.GetRandomCatImageUseCase
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class DetailViewModel : ViewModel(), KoinComponent {
    
    private val getRandomCatImageUseCase: GetRandomCatImageUseCase by inject()
    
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
            
            getRandomCatImageUseCase()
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
