package com.example.cookbookapp.di

import android.content.Context
import androidx.room.Room
import com.example.cookbookapp.data.local.AppDatabase
import com.example.cookbookapp.data.local.CategoryDao
import com.example.cookbookapp.data.local.RecipeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module // Isto identifica esta classe como um módulo do Hilt
@InstallIn(SingletonComponent::class) // As "peças" criadas aqui viverão enquanto a app estiver aberta
object AppModule {

    // Ensina o Hilt a criar a nossa AppDatabase.
    @Provides
    @Singleton // @Singleton garante que só existe UMA instância da base de dados na app inteira.
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "cookbook_db" // Nome do ficheiro da base de dados
        ).build()
    }

    // Ensina o Hilt a fornecer o CategoryDao. Ele sabe que precisa da AppDatabase para o fazer.
    @Provides
    @Singleton
    fun provideCategoryDao(appDatabase: AppDatabase): CategoryDao {
        return appDatabase.categoryDao()
    }

    // Ensina o Hilt a fornecer o RecipeDao.
    @Provides
    @Singleton
    fun provideRecipeDao(appDatabase: AppDatabase): RecipeDao {
        return appDatabase.recipeDao()
    }
}