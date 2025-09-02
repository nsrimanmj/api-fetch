package com.project.animeactivity.models

data class AnimeResponse(
    val data: List<Anime>,
    val pagination: Pagination
)

data class Anime(
    val malId: Int,
    val url: String,
    val type: String,
    val source: String,
    val episodes: Int,
    val status: String,
    val titleEnglish: String,
    val synopsis: String,
    val season: String,
    val year: String
)

data class Pagination(
    val lastVisiblePage: Int,
    val hasNext: Boolean
)