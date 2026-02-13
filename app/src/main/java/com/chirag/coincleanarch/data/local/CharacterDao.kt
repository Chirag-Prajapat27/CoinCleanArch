package com.chirag.coincleanarch.data.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.chirag.coincleanarch.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {

    @Query("SELECT * FROM character_table")
    fun getPosts(): Flow<List<CharacterEntity>>

    @Query("SELECT * FROM character_table WHERE id = :id")
    suspend fun getCharacterById(id: String): CharacterEntity

    @Query("SELECT * FROM character_table ORDER BY id ASC")
    fun getCharactersPagingSource(): PagingSource<Int, CharacterEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacters(characters: List<CharacterEntity>)

    @Query("DELETE FROM character_table")
    suspend fun deleteAllCharacters()
}
