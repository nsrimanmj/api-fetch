package com.project.animeactivity.viewmodels

import androidx.lifecycle.ViewModel
import com.project.animeactivity.models.Anime
import com.project.animeactivity.repositories.AnimeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AnimeViewModel: ViewModel() {
    private val animeRepository = AnimeRepository()

    private val _animeList = MutableStateFlow<List<Anime>>(emptyList())
    val animeList: StateFlow<List<Anime>> = _animeList

}