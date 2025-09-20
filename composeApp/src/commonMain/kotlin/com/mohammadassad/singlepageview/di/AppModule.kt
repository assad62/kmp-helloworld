package com.mohammadassad.singlepageview.di

import com.mohammadassad.singlepageview.data.api.CatApiService
import com.mohammadassad.singlepageview.data.repository.CatRepository
import org.koin.dsl.module

val appModule = module {
    single<CatApiService> { CatApiService() }
    single<CatRepository> { CatRepository(get()) }
}
