package com.project.animeactivity.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.animeactivity.models.Anime
import com.project.animeactivity.repositories.AnimeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AnimeViewModel: ViewModel() {
    private val animeRepository = AnimeRepository()

    private val _animeList = MutableStateFlow<List<Anime>>(emptyList())
    val animeList: StateFlow<List<Anime>> = _animeList

    init {
        loadAnimeDetails()
    }
    fun loadAnimeDetails() {
        viewModelScope.launch {
            _animeList.value = animeRepository.getAnimeDetails(3).data
        }
    }

}