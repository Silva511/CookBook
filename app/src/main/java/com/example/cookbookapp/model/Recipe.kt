package com.example.cookbookapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class Recipe(
    @PrimaryKey val id: String,
    val name: String,
    val imageUrl: String,
    val durationInMinutes: Int,
    val ingredients: String,
    val instructions: String,
    val categoryId: String // Chave para ligar à categoria
)