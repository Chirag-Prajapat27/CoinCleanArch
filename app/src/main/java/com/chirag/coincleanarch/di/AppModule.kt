package com.chirag.coincleanarch.di

import com.chirag.coincleanarch.core.util.Constants.BASE_URL
import com.chirag.coincleanarch.data.remote.ApiLoggerInterceptor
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

/*    @Provides
    @Singleton
    fun provideLoggingInterceptor() : HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

//        return HttpLoggingInterceptor().apply {
//            level = if (BuildConfig.DEBUG) {
//                HttpLoggingInterceptor.Level.BODY
//            } else {
//                HttpLoggingInterceptor.Level.NONE
//            }
//        }
    }*/

    @Provides
    @Singleton
        fun provideOkHttpClient(apiLoggerInterceptor: ApiLoggerInterceptor) : OkHttpClient {
            return OkHttpClient.Builder()
                .addInterceptor(apiLoggerInterceptor)
                .build()
        }

    @Provides
    @Singleton
    fun provideRetrofitInstance(okHttpClient: OkHttpClient) : Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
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