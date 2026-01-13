package com.example.tarearetrofit.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tarearetrofit.repository.FilmProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FilmViewModel (private val provider: FilmProvider): ViewModel(){
    private val _uiState = MutableStateFlow<CharacterUiState>(CharacterUiState.Idle)
    val uiState: StateFlow<CharacterUiState> = _uiState

    fun loadFilm(id: Int)
    {
        viewModelScope.launch {

            _uiState.value = CharacterUiState.Loading

            provider.getFilm(id)
                .onSuccess { film -> _uiState.value = FilmUiState.Success(film) }
                .onFailure { _ -> _uiState.value = CharacterUiState.Error("Se produjo un error") }
        }
    }

    fun loadAllCharacters(id: Int){
        viewModelScope.launch {
            _uiState.value = CharacterUiState.Loading
            provider.getFilms(id)
                .onSuccess { film -> _uiState.value = CharacterUiState.SuccesList(films) }
                .onFailure { _ -> _uiState.value = CharacterUiState.Error("Se produjo un error") }
        }
    }
}