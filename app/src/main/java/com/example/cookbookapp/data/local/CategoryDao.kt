package com.example.cookbookapp.data.local

import androidx.room.*
import com.example.cookbookapp.model.Category // <-- A IMPORTAÇÃO CORRETA!
import kotlinx.coroutines.flow.Flow

@Dao // Anotação que identifica isto como um DAO para o Room
interface CategoryDao {

    // Insere uma nova categoria. Se já existir, substitui.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: Category)

    // Obtém todas as categorias ordenadas por nome.
    // O Flow garante que a lista é atualizada automaticamente se houver mudanças.
    @Query("SELECT * FROM categories ORDER BY name ASC")
    fun getAllCategories(): Flow<List<Category>>

    // Obtém uma única categoria pelo seu ID.
    @Query("SELECT * FROM categories WHERE id = :categoryId")
    fun getCategoryById(categoryId: String): Flow<Category?>

    // Elimina uma categoria.
    @Delete
    suspend fun deleteCategory(category: Category)
}