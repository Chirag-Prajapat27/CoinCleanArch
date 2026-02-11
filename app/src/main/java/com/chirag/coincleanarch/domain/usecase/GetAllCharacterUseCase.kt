package com.chirag.coincleanarch.domain.usecase

import com.chirag.coincleanarch.domain.repository.CharacterRepository
import javax.inject.Inject

class GetAllCharacterUseCase @Inject constructor(private val repository: CharacterRepository) {
    operator fun invoke() = repository.getAllCharacters()
}