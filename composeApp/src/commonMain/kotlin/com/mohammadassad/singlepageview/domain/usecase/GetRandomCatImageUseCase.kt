package com.mohammadassad.singlepageview.domain.usecase

import com.mohammadassad.singlepageview.domain.model.CatImage
import com.mohammadassad.singlepageview.domain.repository.CatRepository

class GetRandomCatImageUseCase(
    private val catRepository: CatRepository
) {
    suspend operator fun invoke(): Result<CatImage> {
        return catRepository.getRandomCatImage()
    }
}
