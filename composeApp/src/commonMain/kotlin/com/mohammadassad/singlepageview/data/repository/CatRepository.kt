package com.mohammadassad.singlepageview.data.repository

import com.mohammadassad.singlepageview.data.api.CatApiService
import com.mohammadassad.singlepageview.data.model.CatImage

class CatRepository(
    private val catApiService: CatApiService
) {
    suspend fun getRandomCatImage(): Result<CatImage> {
        return catApiService.getRandomCatImage()
    }
}
