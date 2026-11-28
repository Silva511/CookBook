package com.example.cookbookapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cookbookapp.data.repository.RecipeRepository
import com.example.cookbookapp.model.Category
import com.example.cookbookapp.model.Recipe
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val repository: RecipeRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    // --- LÓGICA DE CATEGORIAS ---

    val allCategories: StateFlow<List<Category>> = repository.getAllCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val categoryId: String? = savedStateHandle["categoryId"]

    val currentCategory: StateFlow<Category?> = if (categoryId != null) {
        repository.getCategoryById(categoryId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    } else {
        flowOf(null).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    }

    // Variáveis e funções para o fluxo de "Criar Categoria"
    private val _categorySaved = MutableStateFlow(false)
    val categorySaved: StateFlow<Boolean> = _categorySaved.asStateFlow()

    // <-- MUDANÇA 1: Função corrigida para corresponder à UI e para notificar o ecrã.
    fun createCategory(name: String) {
        if (name.isBlank()) return
        viewModelScope.launch {
            val newCategory = Category(
                id = UUID.randomUUID().toString(),
                name = name,
                description = "", // Passamos uma descrição vazia por agora
                imageUrl = ""
            )
            repository.insertCategory(newCategory)
            _categorySaved.value = true // Avisa a UI que a categoria foi guardada
        }
    }

    // <-- MUDANÇA 2: Função adicionada para "resetar" o evento.
    fun onCategorySaveHandled() {
        _categorySaved.value = false
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch {
            repository.deleteCategory(category)
        }
    }


    // --- LÓGICA DE RECEITAS ---

    val recipesForCategory: StateFlow<List<Recipe>> = if (categoryId != null) {
        repository.getRecipesForCategory(categoryId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    } else {
        flowOf(emptyList<Recipe>()).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    }

    private val _recipeSaved = MutableStateFlow(false)
    val recipeSaved: StateFlow<Boolean> = _recipeSaved.asStateFlow() // Corrigido para expor o StateFlow imutável

    fun createRecipe(
        name: String,
        duration: Int,
        ingredients: String,
        instructions: String
    ) {
        if (categoryId == null) return

        viewModelScope.launch {
            val newRecipe = Recipe(
                id = UUID.randomUUID().toString(),
                name = name,
                durationInMinutes = duration,
                ingredients = ingredients,
                instructions = instructions,
                categoryId = categoryId,
                imageUrl = ""
            )
            repository.insertRecipe(newRecipe)
            _recipeSaved.value = true
        }
    }

    fun onRecipeSaveHandled() {
        _recipeSaved.value = false
    }
}