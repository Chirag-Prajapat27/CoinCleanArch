package com.chirag.coincleanarch.domain.repository

import androidx.paging.PagingData
import com.chirag.coincleanarch.core.common.Resource
import com.chirag.coincleanarch.domain.model.Characters
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {

    fun getAllCharacters(): Flow<Resource<List<Characters>>>

    fun getCharacterByPagination(): Flow<PagingData<Characters>>

    suspend fun getCharacterById(id: String): Characters

//    suspend fun refreshCharacters()
}