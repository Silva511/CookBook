package com.example.cookbookapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.cookbookapp.model.Category
import com.example.cookbookapp.model.Recipe

// Anotação principal que define a base de dados.
// Listamos todas as nossas "tabelas" (Entidades) aqui.
@Database(entities = [Category::class, Recipe::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // A base de dados precisa de saber sobre cada DAO.
    abstract fun categoryDao(): CategoryDao
    abstract fun recipeDao(): RecipeDao
}