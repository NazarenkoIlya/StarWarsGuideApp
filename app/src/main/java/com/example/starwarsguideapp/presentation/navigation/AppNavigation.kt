package com.example.starwarsguideapp.presentation.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.starwarsguideapp.presentation.screens.character.CharacterScreen
import com.example.starwarsguideapp.presentation.screens.characterlist.CharacterListScreen

sealed class Screen(val route: String) {
    object CharacterList : Screen("character_list")

    data class Character(val id: Int, val name: String) :
        Screen("character/{id}/{name}") {
        companion object {
            fun createRoute(id: Int, name: String): String {
                return "character/$id/$name"
            }

            const val ROUTE = "character/{id}/{name}"
        }
    }
}

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navHostController,
        startDestination = Screen.CharacterList.route
    ) {
        composable(Screen.CharacterList.route) {
            CharacterListScreen { navigateTo ->
                navHostController.navigate(navigateTo)
            }
        }

        composable(
            route = Screen.Character.ROUTE,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                    nullable = false
                },
                navArgument("name") {
                    type = NavType.StringType
                    nullable = false
                })
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("id") ?: return@composable
            val name = backStackEntry.arguments?.getString("name") ?: return@composable
            CharacterScreen(
                id = id,
                name = name,
                onBackClick = { navHostController.popBackStack() },
            )
        }
    }
}
