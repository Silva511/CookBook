package com.example.cookbookapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.cookbookapp.ui.navigation.AppNavigation
import com.example.cookbookapp.ui.theme.CookBookAppTheme
import dagger.hilt.android.AndroidEntryPoint

// (MUITO IMPORTANTE) Esta anotação ativa a Injeção de Dependência (Hilt) neste ecrã.
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Aplica o nosso tema personalizado a toda a aplicação contida aqui.
            CookBookAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Inicia o nosso sistema de navegação.
                    // É aqui que a "magia" acontece e os ecrãs são mostrados.
                    AppNavigation()
                }
            }
        }
    }
}