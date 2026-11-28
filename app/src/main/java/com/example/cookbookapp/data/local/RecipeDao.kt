package com.example.cookbookapp.data.local

import androidx.room.*
import com.example.cookbookapp.model.Recipe
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipe(recipe: Recipe)

    // Obtém apenas as receitas de uma categoria específica.
    @Query("SELECT * FROM recipes WHERE categoryId = :categoryId ORDER BY name ASC")
    fun getRecipesForCategory(categoryId: String): Flow<List<Recipe>>

    @Delete
    suspend fun deleteRecipe(recipe: Recipe)
}