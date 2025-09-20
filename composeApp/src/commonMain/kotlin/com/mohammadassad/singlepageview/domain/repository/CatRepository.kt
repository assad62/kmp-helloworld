package com.mohammadassad.singlepageview.domain.repository

import com.mohammadassad.singlepageview.domain.model.CatImage

interface CatRepository {
    suspend fun getRandomCatImage(): Result<CatImage>
}
