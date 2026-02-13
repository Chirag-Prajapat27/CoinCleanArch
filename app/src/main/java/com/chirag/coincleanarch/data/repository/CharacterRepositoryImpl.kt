package com.chirag.coincleanarch.data.repository

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.chirag.coincleanarch.core.common.Resource
import com.chirag.coincleanarch.data.local.AppDatabase
import com.chirag.coincleanarch.data.remote.ApiService
import com.chirag.coincleanarch.data.local.CharacterDao
import com.chirag.coincleanarch.data.mapper.toCharacterEntity
import com.chirag.coincleanarch.data.mapper.toDomainCharacters
import com.chirag.coincleanarch.domain.model.Characters
import com.chirag.coincleanarch.domain.repository.CharacterRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CharacterRepositoryImpl @Inject constructor(
    private val characterApi: ApiService,
    private val charactersDao: CharacterDao,
    private val appDatabase: AppDatabase //Pagination
) : CharacterRepository {


    override fun getAllCharacters(): Flow<Resource<List<Characters>>> {

        return charactersDao.getPosts()
            .map { entities ->
                Log.d("DB_DEBUG", "DB size: ${entities.size}")
                entities.map { it.toDomainCharacters() }
            }
            .map<List<Characters>, Resource<List<Characters>>> {
                Resource.Success(it)
            }
            .onStart {
                emit(Resource.Loading())

                try {
                    val remoteData = characterApi.getAllCharacter()
                    charactersDao.insertCharacters(
                        remoteData.map {
                            it.toCharacterEntity()
                        })
                } catch (e: Exception) {
                    emit(Resource.Error(e.message.toString()))
                }
            }.flowOn(Dispatchers.IO)
    }

    override fun getCharacterByPagination(): Flow<PagingData<Characters>> {
        val paginationSourceFactory = {
            appDatabase.characterDao().getCharactersPagingSource()
        }

        return Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = paginationSourceFactory
        ).flow.map { pagingData ->
            pagingData.map {
                it.toDomainCharacters()
            }
        }
    }

    override suspend fun getCharacterById(id: String): Characters {

        val entity = charactersDao.getCharacterById(id)

        return entity.toDomainCharacters()

    }


    /*override fun getAllCharacters(): Flow<Resource<List<Characters>>> = flow{
      emit(Resource.Loading())

      val result = characterApi.getAllCharacter().map {
          it.toDomainCharacters()
      }
      Log.d("Result", "getAllCharacters: $result")
      emit(Resource.Success(result))

    }.flowOn(Dispatchers.IO)
      .catch {
          emit(Resource.Error(it.message.toString()))
    }*/
}


