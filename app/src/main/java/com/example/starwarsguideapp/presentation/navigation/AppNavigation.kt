package com.example.starwarsguideapp.presentation.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.starwarsguideapp.presentation.screens.characterlist.CharacterListScreen

sealed class Screen(val route: String) {
    object CharacterList : Screen("character_list")
    object Character : Screen("character")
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
    }
}
