package com.example.cookbookapp.ui.screens.admin

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cookbookapp.model.Category
import com.example.cookbookapp.viewmodel.AdminViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminCategoryListScreen(
    viewModel: AdminViewModel = hiltViewModel(),
    onCategoryClick: (String) -> Unit,
    onAddCategory: () -> Unit
) {
    val categories by viewModel.allCategories.collectAsState()
    val categorySaved by viewModel.categorySaved.collectAsState() // <-- ADIÇÃO 1
    val snackbarHostState = remember { SnackbarHostState() }      // <-- ADIÇÃO 2

    // <-- ADIÇÃO 3: O bloco que vai mostrar a notificação
    LaunchedEffect(categorySaved) {
        if (categorySaved) {
            snackbarHostState.showSnackbar("Categoria guardada com sucesso!")
            viewModel.onCategorySaveHandled() // Avisa o ViewModel que a mensagem já foi mostrada
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Gerir Categorias") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddCategory) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Nova Categoria")
            }
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) } // <-- ADIÇÃO 4
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(categories, key = { it.id }) { category ->
                CategoryListItem(
                    category = category,
                    onClick = { onCategoryClick(category.id) },
                    onDelete = { viewModel.deleteCategory(category) }
                )
            }
        }
    }
}

@Composable
private fun CategoryListItem(category: Category, onClick: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(category.name, modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar ${category.name}", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}