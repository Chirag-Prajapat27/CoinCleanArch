package com.chirag.coincleanarch.domain.usecase

import androidx.paging.PagingData
import com.chirag.coincleanarch.domain.model.Characters
import com.chirag.coincleanarch.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllCharacterPaginationUseCase @Inject constructor(
    private val repository: CharacterRepository
) {

    operator fun invoke() : Flow<PagingData<Characters>> {
        return repository.getCharacterByPagination()
    }

}