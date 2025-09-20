package com.mohammadassad.singlepageview.di

import com.mohammadassad.singlepageview.data.api.CatApiService
import com.mohammadassad.singlepageview.data.repository.CatRepositoryImpl
import com.mohammadassad.singlepageview.domain.repository.CatRepository
import com.mohammadassad.singlepageview.domain.usecase.GetRandomCatImageUseCase
import org.koin.dsl.module

val appModule = module {
    // Data layer
    single { CatApiService() }
    single<CatRepository> { CatRepositoryImpl(get()) }
    
    // Domain layer
    single { GetRandomCatImageUseCase(get()) }
}
