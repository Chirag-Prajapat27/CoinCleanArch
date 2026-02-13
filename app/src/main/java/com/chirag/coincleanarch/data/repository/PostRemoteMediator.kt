package com.chirag.coincleanarch.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.chirag.coincleanarch.data.local.AppDatabase
import com.chirag.coincleanarch.data.local.entity.CharacterEntity
import com.chirag.coincleanarch.data.mapper.toCharacterEntity
import com.chirag.coincleanarch.data.remote.ApiService
import okio.IOException

@OptIn(ExperimentalPagingApi::class)
class PostRemoteMediator(
    private val api: ApiService,
    private val db: AppDatabase
) : RemoteMediator<Int, CharacterEntity>() {


    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, CharacterEntity>
    ): MediatorResult {

        val page = when (loadType) {
            LoadType.REFRESH -> 1
            LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
            LoadType.APPEND -> {
                val lastItem = state.lastItemOrNull()
                if (lastItem == null) {
                    1
                } else {
                    (lastItem.id.toInt() / state.config.pageSize) + 1
                }
            }
        }

        return try {

            val response = api.getAllCharacter()

            db.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    db.characterDao().deleteAllCharacters()
                }
                db.characterDao().insertCharacters(
                    response.map { it.toCharacterEntity() }
                )
            }

            MediatorResult.Success(endOfPaginationReached = response.isEmpty())

        } catch (e: IOException) {
            MediatorResult.Error(e)
        } catch (e: Exception) {
            MediatorResult.Error(e)
        }

    }

}