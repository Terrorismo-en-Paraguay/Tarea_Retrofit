package com.example.tarearetrofit.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tarearetrofit.repository.FilmProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.ArrayList

class FilmViewModel (private val provider: FilmProvider): ViewModel(){
    private val _uiState = MutableStateFlow<FilmUiState>(FilmUiState.Idle)
    val uiState: StateFlow<FilmUiState> = _uiState

    fun loadFilm(id: Int)
    {
        viewModelScope.launch {

            _uiState.value = FilmUiState.Loading

            provider.getFilm(id)
                .onSuccess { film -> _uiState.value = FilmUiState.Success(film) }
                .onFailure { _ -> _uiState.value = FilmUiState.Error("Se produjo un error") }
        }
    }

    fun loadAllFilms(id: ArrayList<String?>?){
        viewModelScope.launch {
            _uiState.value = FilmUiState.Loading
            provider.getFilms(id as kotlin.collections.ArrayList<String>)
                .onSuccess { films -> _uiState.value = FilmUiState.SuccesList(films) }
                .onFailure { message -> _uiState.value = FilmUiState.Error(message.message!!) }
        }
    }
}