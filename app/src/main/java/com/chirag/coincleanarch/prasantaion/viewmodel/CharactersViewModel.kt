package com.chirag.coincleanarch.prasantaion.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.chirag.coincleanarch.core.common.Resource
import com.chirag.coincleanarch.domain.usecase.GetAllCharacterPaginationUseCase
import com.chirag.coincleanarch.domain.usecase.GetAllCharacterUseCase
import com.chirag.coincleanarch.prasantaion.state.CharacterState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val useCase: GetAllCharacterUseCase,
    private val paginationUseCase: GetAllCharacterPaginationUseCase
) : ViewModel() {

    // For Pagination
    val pagedCharacters = paginationUseCase()
        .cachedIn(viewModelScope)

    private val _charactersState = MutableStateFlow(CharacterState())

    val characterState : StateFlow<CharacterState>
        get() = _charactersState

    init {
        getAllCharacters()
    }

    private fun getAllCharacters() {
        useCase().onEach {
            when(it) {
                is Resource.Error -> {
                    _charactersState.value = CharacterState().copy(errorMsg = it.message)
                }
                is Resource.Loading -> {
                    _charactersState.value = CharacterState().copy(isLoading = true)
                }
                is Resource.Success -> {
                    _charactersState.value = CharacterState().copy(characters = it.data)
                }
            }
        }.launchIn(viewModelScope)
    }
}