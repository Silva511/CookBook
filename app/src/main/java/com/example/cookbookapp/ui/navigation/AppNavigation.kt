package com.example.cookbookapp.ui.navigation

// Bloco de importações completo
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.cookbookapp.ui.screens.admin.AdminCategoryListScreen
import com.example.cookbookapp.ui.screens.admin.AdminRecipeListScreen
import com.example.cookbookapp.ui.screens.admin.CreateCategoryScreen
import com.example.cookbookapp.ui.screens.admin.CreateRecipeScreen

// Objeto para centralizar os nomes das rotas e evitar erros de digitação
object AdminRoutes {
    const val CATEGORY_LIST = "admin_category_list"
    const val RECIPE_LIST = "admin_recipe_list/{categoryId}"
    const val CREATE_CATEGORY = "admin_create_category"
    const val CREATE_RECIPE = "admin_create_recipe/{categoryId}"

    fun recipeListRoute(categoryId: String) = "admin_recipe_list/$categoryId"
    fun createRecipeRoute(categoryId: String) = "admin_create_recipe/$categoryId"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "admin_flow") {

        navigation(startDestination = AdminRoutes.CATEGORY_LIST, route = "admin_flow") {

            composable(AdminRoutes.CATEGORY_LIST) {
                AdminCategoryListScreen(
                    onCategoryClick = { categoryId ->
                        navController.navigate(AdminRoutes.recipeListRoute(categoryId))
                    },
                    onAddCategory = {
                        navController.navigate(AdminRoutes.CREATE_CATEGORY)
                    }
                )
            }

            composable(
                route = AdminRoutes.RECIPE_LIST,
                arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
            ) {
                AdminRecipeListScreen(
                    onBackPressed = { navController.popBackStack() },
                    onAddRecipe = { categoryId ->
                        navController.navigate(AdminRoutes.createRecipeRoute(categoryId))
                    },
                    onEditRecipe = { /* Lógica futura */ }
                )
            }

            composable(AdminRoutes.CREATE_CATEGORY) {
                CreateCategoryScreen(
                    onCategorySaved = { navController.popBackStack() },
                    onBackPressed = { navController.popBackStack() }
                )
            }

            composable(
                route = AdminRoutes.CREATE_RECIPE,
                arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
            ) {
                CreateRecipeScreen(
                    onRecipeSaved = { navController.popBackStack() },
                    onBackPressed = { navController.popBackStack() }
                )
            }
        }
    }
}