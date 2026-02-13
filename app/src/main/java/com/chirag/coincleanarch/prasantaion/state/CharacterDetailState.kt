package com.chirag.coincleanarch.prasantaion.state

import com.chirag.coincleanarch.domain.model.Characters

data class CharacterDetailState(
    val character: Characters? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
