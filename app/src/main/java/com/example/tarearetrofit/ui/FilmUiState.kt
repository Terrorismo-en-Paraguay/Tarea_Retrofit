package com.example.tarearetrofit.ui

import com.example.tarearetrofit.recyclerview.Film

sealed class FilmUiState {
    object Idle : FilmUiState()
    object Loading : FilmUiState()
    data class Success(val film : com.example.tarearetrofit.recyclerview.Film) : FilmUiState()
    data class SuccesList(val list: List<Film>) : FilmUiState()
    data class Error(val message: String) : FilmUiState()
}