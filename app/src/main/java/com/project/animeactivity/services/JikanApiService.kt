package com.project.animeactivity.services

import com.project.animeactivity.models.AnimeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface JikanApiService {
    @GET("anime")
    suspend fun getAnime(
        @Query("page") page: Int
    ): AnimeResponse
}