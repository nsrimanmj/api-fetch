package com.project.animeactivity.repositories

import com.project.animeactivity.models.AnimeResponse
import com.project.animeactivity.services.ApiClient

class AnimeRepository {
    suspend fun getAnimeDetails(page: Int): AnimeResponse {
        return ApiClient.api.getAnime(page)
    }
}