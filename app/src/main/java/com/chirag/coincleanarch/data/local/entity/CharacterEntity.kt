package com.chirag.coincleanarch.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "character_table")
data class CharacterEntity(
    @PrimaryKey
    val id: String,
    val actor: String,
    val image: String,
    val name: String,
    val house: String,
)
