package com.mohammadassad.singlepageview.data.api

import com.mohammadassad.singlepageview.data.model.CatImage
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class CatApiService {
    private val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
        install(Logging) {
            level = LogLevel.INFO
        }
    }
    
    private val baseUrl = "https://api.thecatapi.com/v1"
    
    suspend fun getRandomCatImage(): Result<CatImage> {
        return try {
            println("CatApiService: Making API call to $baseUrl/images/search")
            val response: List<CatImage> = httpClient.get("$baseUrl/images/search").body()
            println("CatApiService: Received response: $response")
            val catImage = response.firstOrNull()
            if (catImage != null) {
                println("CatApiService: Successfully got cat image: $catImage")
                Result.success(catImage)
            } else {
                println("CatApiService: No cat image found in response")
                Result.failure(Exception("No cat image found"))
            }
        } catch (e: Exception) {
            println("CatApiService: Exception occurred: ${e.message}")
            Result.failure(e)
        }
    }
    
    fun close() {
        httpClient.close()
    }
}
