package com.chirag.coincleanarch.di

import com.chirag.coincleanarch.core.util.Constants.BASE_URL
import com.chirag.coincleanarch.data.remote.ApiService
import com.chirag.coincleanarch.data.repository.CharacterRepositoryImpl
import com.chirag.coincleanarch.domain.repository.CharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class AppModule {

    @Provides
    @Singleton
    fun provideRetrofitInstance() : Retrofit {

        // 1️⃣ Create logging interceptor
        val logging = HttpLoggingInterceptor { message ->
            println("API_LOG: $message") // prints to Logcat
        }.apply {
            level = HttpLoggingInterceptor.Level.BODY // log headers + body
        }

        // 2️⃣ Build OkHttp client
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()


        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideCharacterApi(retrofit: Retrofit) : ApiService = retrofit.create(ApiService::class.java)

  /*  @Provides
    @Singleton
    fun provideCharacterRepository(api: ApiService) : CharacterRepository {
        return CharacterRepositoryImpl(api)
    }*/

}