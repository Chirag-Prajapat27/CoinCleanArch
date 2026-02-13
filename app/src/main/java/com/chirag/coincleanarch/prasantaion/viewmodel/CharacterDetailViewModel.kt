package com.chirag.coincleanarch.prasantaion.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chirag.coincleanarch.domain.repository.CharacterRepository
import com.chirag.coincleanarch.prasantaion.state.CharacterDetailState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: CharacterRepository
) : ViewModel() {

    private val characterId: String =
        savedStateHandle["characterId"] ?: ""

    private val _state = MutableStateFlow<CharacterDetailState>(CharacterDetailState())
    val state: StateFlow<CharacterDetailState> = _state

    init {
        getCharacterById()
    }

    private fun getCharacterById() {
        viewModelScope.launch {
            val character = repository.getCharacterById(characterId)
            _state.value = CharacterDetailState(character = character)
        }
    }
}
