package com.example.cookbookapp.data.repository

import com.example.cookbookapp.data.local.CategoryDao
import com.example.cookbookapp.data.local.RecipeDao
import com.example.cookbookapp.model.Category
import com.example.cookbookapp.model.Recipe
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// A anotação @Inject no construtor diz ao Hilt como criar um RecipeRepository.
// Ele sabe que precisa de um CategoryDao e um RecipeDao, que aprenderemos a fornecer no próximo passo.
class RecipeRepository @Inject constructor(
    private val categoryDao: CategoryDao,
    private val recipeDao: RecipeDao
) {
    // --- Funções para Categoria ---
    // Estas funções simplesmente chamam os métodos correspondentes no DAO.
    suspend fun insertCategory(category: Category) = categoryDao.insertCategory(category)
    suspend fun deleteCategory(category: Category) = categoryDao.deleteCategory(category)
    fun getAllCategories(): Flow<List<Category>> = categoryDao.getAllCategories()
    fun getCategoryById(categoryId: String): Flow<Category?> = categoryDao.getCategoryById(categoryId)

    // --- Funções para Receita ---
    suspend fun insertRecipe(recipe: Recipe) = recipeDao.insertRecipe(recipe)
    suspend fun deleteRecipe(recipe: Recipe) = recipeDao.deleteRecipe(recipe)
    fun getRecipesForCategory(categoryId: String): Flow<List<Recipe>> = recipeDao.getRecipesForCategory(categoryId)
}