package com.yamazaki.recipebookapp.di

import android.content.Context
import androidx.room.Room
import com.yamazaki.recipebookapp.data.local.RecipeDatabase
import com.yamazaki.recipebookapp.data.remote.RecipeBookApiService
import com.yamazaki.recipebookapp.data.repository.RecipeBookRepositoryImpl
import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Binds
    @Singleton
    fun bindRecipeBookRepository(
        recipeBookRepositoryImpl: RecipeBookRepositoryImpl
    ): RecipeBookRepository

    companion object {

        @Provides
        @Singleton
        fun provideJson(): Json {
            return Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
            }
        }

        @Provides
        @Singleton
        fun provideConverterFactory(
            json: Json
        ): Converter.Factory {
            return json.asConverterFactory("application/json".toMediaType())
        }

        @Provides
        @Singleton
        fun provideRetrofit(
            factory: Converter.Factory
        ): Retrofit {
            return Retrofit.Builder()
                .baseUrl("https://www.themealdb.com/api/json/v1/1/")
                .addConverterFactory(factory)
                .build()
        }

        @Provides
        @Singleton
        fun provideApiService(
            retrofit: Retrofit
        ): RecipeBookApiService {
            return retrofit.create()
        }

        @Provides
        @Singleton
        fun provideRecipeDatabase(
            @ApplicationContext
            context: Context
        ): RecipeDatabase {
            return Room.databaseBuilder(
                context,
                RecipeDatabase::class.java,
                "recipe_database"
            ).build()
        }

        @Provides
        @Singleton
        fun provideRecipeDao(
            recipeDatabase: RecipeDatabase
        ) = recipeDatabase.recipeDao()

    }
}