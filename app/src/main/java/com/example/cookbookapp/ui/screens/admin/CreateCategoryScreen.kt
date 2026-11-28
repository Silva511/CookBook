package com.example.cookbookapp.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cookbookapp.viewmodel.AdminViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateRecipeScreen(
    viewModel: AdminViewModel = hiltViewModel(),
    onRecipeSaved: () -> Unit,
    onBackPressed: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var ingredients by remember { mutableStateOf("") }
    var instructions by remember { mutableStateOf("") }

    val isButtonEnabled = name.isNotBlank() && duration.isNotBlank() &&
            ingredients.isNotBlank() && instructions.isNotBlank()

    val recipeSaved by viewModel.recipeSaved.collectAsState()
    LaunchedEffect(recipeSaved) {
        if (recipeSaved) {
            onRecipeSaved()
            viewModel.onRecipeSaveHandled()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Adicionar Nova Receita") },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome da Receita") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duração em minutos") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = ingredients, onValueChange = { ingredients = it }, label = { Text("Ingredientes (um por linha)") }, modifier = Modifier.fillMaxWidth().height(150.dp))
            OutlinedTextField(value = instructions, onValueChange = { instructions = it }, label = { Text("Instruções") }, modifier = Modifier.fillMaxWidth().height(200.dp))

            Button(
                onClick = {
                    viewModel.createRecipe(
                        name = name,
                        duration = duration.toIntOrNull() ?: 0,
                        ingredients = ingredients,
                        instructions = instructions
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = isButtonEnabled
            ) {
                Text("Salvar Receita")
            }
        }
    }
}

// COLE ESTE CÓDIGO NO LUGAR DA CLASSE ERRADA
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateCategoryScreen(
    viewModel: AdminViewModel = hiltViewModel(),
    onCategorySaved: () -> Unit, // Assinatura correta
    onBackPressed: () -> Unit   // Assinatura correta
) {
    var categoryName by remember { mutableStateOf("") }
    val isButtonEnabled = categoryName.isNotBlank()

    // Observa se a categoria foi guardada para então navegar para trás
    val categorySaved by viewModel.categorySaved.collectAsState()
    LaunchedEffect(categorySaved) {
        if (categorySaved) {
            onCategorySaved() // Navega para trás
            viewModel.onCategorySaveHandled() // "Limpa" o evento
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Adicionar Nova Categoria") },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = categoryName,
                onValueChange = { categoryName = it },
                label = { Text("Nome da Categoria") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Button(
                onClick = {
                    // Lógica para o botão de guardar
                    viewModel.createCategory(categoryName)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = isButtonEnabled
            ) {
                Text("Salvar Categoria")
            }
        }
    }
}
