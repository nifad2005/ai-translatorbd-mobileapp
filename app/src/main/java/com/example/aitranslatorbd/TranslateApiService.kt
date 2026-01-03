package com.example.aitranslatorbd

import retrofit2.http.GET
import retrofit2.http.Path

interface TranslateApiService {
    @GET("/{prompt}")
    suspend fun translate(@Path("prompt") prompt: String): String
}
