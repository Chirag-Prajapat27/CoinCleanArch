package com.chirag.coincleanarch.data.mapper

import com.chirag.coincleanarch.data.remote.dto.CharactersDto
import com.chirag.coincleanarch.data.local.entity.CharacterEntity
import com.chirag.coincleanarch.domain.model.Characters

fun CharactersDto.toDomainCharacters() : Characters {
    return Characters(actor, id, image, name, house)
}

fun CharactersDto.toCharacterEntity() : CharacterEntity {
    return CharacterEntity(id = id, actor = actor, image = image, name = name, house = house)
}

fun CharacterEntity.toDomainCharacters() : Characters {
    return Characters(actor, id, image, name, house)
}