package com.mohammadassad.singlepageview.data.repository

import com.mohammadassad.singlepageview.data.api.CatApiService
import com.mohammadassad.singlepageview.data.mapper.CatImageMapper
import com.mohammadassad.singlepageview.domain.model.CatImage
import com.mohammadassad.singlepageview.domain.repository.CatRepository as DomainCatRepository

class CatRepositoryImpl(
    private val catApiService: CatApiService
) : DomainCatRepository {
    override suspend fun getRandomCatImage(): Result<CatImage> {
        return catApiService.getRandomCatImage()
            .map { dataCatImage ->
                CatImageMapper.toDomain(dataCatImage)
            }
    }
}
