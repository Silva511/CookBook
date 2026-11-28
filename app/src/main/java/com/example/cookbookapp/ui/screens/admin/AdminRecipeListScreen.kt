package com.example.cookbookapp.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.cookbookapp.model.Recipe
import com.example.cookbookapp.viewmodel.AdminViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminRecipeListScreen(
    viewModel: AdminViewModel = hiltViewModel(),
    onBackPressed: () -> Unit,
    onAddRecipe: (categoryId: String) -> Unit,
    onEditRecipe: (recipeId: String) -> Unit
) {
    val recipes by viewModel.recipesForCategory.collectAsState()
    val category by viewModel.currentCategory.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Receitas de ${category?.name ?: "..."}", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                category?.id?.let { catId ->
                    onAddRecipe(catId)
                }
            }) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Nova Receita")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(recipes, key = { it.id }) { recipe ->
                RecipeListItem(
                    recipe = recipe,
                    onEdit = { onEditRecipe(recipe.id) },
                    onDelete = { /* viewModel.deleteRecipe(recipe) */ }
                )
            }
        }
    }
}

@Composable
private fun RecipeListItem(recipe: Recipe, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AsyncImage(
                model = recipe.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(64.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )
            Text(recipe.name, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            IconButton(onClick = onEdit, modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)) {
                Icon(Icons.Default.Edit, contentDescription = "Editar ${recipe.name}")
            }
            IconButton(onClick = onDelete, modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar ${recipe.name}", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}