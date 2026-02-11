package com.chirag.coincleanarch.prasantaion.state

import com.chirag.coincleanarch.domain.model.Characters

data class CharacterState(
    val characters : List<Characters> ? = emptyList(),
    val errorMsg: String? = "",
    val isLoading: Boolean = false
) {

}