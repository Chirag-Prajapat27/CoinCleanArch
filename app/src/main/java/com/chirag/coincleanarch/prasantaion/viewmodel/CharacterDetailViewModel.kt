package com.chirag.coincleanarch.prasantaion.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chirag.coincleanarch.domain.repository.CharacterRepository
import com.chirag.coincleanarch.domain.usecase.GetCharacterUseCase
import com.chirag.coincleanarch.prasantaion.state.CharacterDetailState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: CharacterRepository,
    private val characterUseCase: GetCharacterUseCase,
) : ViewModel() {

    private val characterId: String =
        savedStateHandle["characterId"] ?: ""

    private val _state = MutableStateFlow<CharacterDetailState>(CharacterDetailState())
    val state: StateFlow<CharacterDetailState> = _state

    init {
        getCharacterById()
    }

    /*private fun getCharacterById() {
        viewModelScope.launch {
            val character = repository.getCharacterById(characterId)
            _state.value = CharacterDetailState(character = character)
        }
    }*/


    private  fun getCharacterById() {
        viewModelScope.launch {
            try {
                _state.value = CharacterDetailState(isLoading = true, errorMsg = null)
                val character = characterUseCase(characterId)
                _state.value = CharacterDetailState(character = character)
            } catch (e: Exception) {
                _state.value = CharacterDetailState(errorMsg = e.localizedMessage ?: "An unexpected error occurred")
            }
        }
    }
}
