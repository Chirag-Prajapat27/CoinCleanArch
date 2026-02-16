package com.chirag.coincleanarch.domain.usecase

import com.chirag.coincleanarch.domain.repository.CharacterRepository
import javax.inject.Inject

class GetCharacterUseCase @Inject constructor(private val repository: CharacterRepository) {
    suspend operator fun invoke(id: String) = repository.getCharacterById(id)
}