package com.chirag.coincleanarch.domain.repository

import com.chirag.coincleanarch.core.common.Resource
import com.chirag.coincleanarch.domain.model.Characters
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {

    fun getAllCharacters(): Flow<Resource<List<Characters>>>

//    suspend fun refreshCharacters()
}