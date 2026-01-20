package com.yamazaki.recipebookapp.presentation.navigation

import android.os.Bundle
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.yamazaki.recipebookapp.presentation.recipedetails.RecipeDetails
import com.yamazaki.recipebookapp.presentation.recipedetails.RecipeDetailsScreen
import com.yamazaki.recipebookapp.presentation.search.SearchScreen


@Composable
fun MainScreen(
    navController: NavHostController = rememberNavController()
) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = currentDestination?.route in listOf(
        Screen.Search.route,
        Screen.Favourites.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any(
                            { it.route == Screen.Search.route }
                        ) == true,
                        onClick = {
                            navController.navigate(Screen.Search.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector =
                                    if (currentDestination?.hierarchy?.any
                                        { it.route == Screen.Search.route } == true
                                    ) Icons.Filled.Home
                                    else Icons.Outlined.Home,
                                contentDescription = "Главная"
                            )
                        },
                        label = {
                            Text(text = "Главная")
                        }
                    )

                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any(
                            { it.route == Screen.Favourites.route }
                        ) == true,
                        onClick = {
                            navController.navigate(Screen.Favourites.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector =
                                    if (currentDestination?.hierarchy?.any
                                        { it.route == Screen.Favourites.route } == true
                                    ) Icons.Filled.Favorite
                                    else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Избранное"
                            )
                        },
                        label = {
                            Text(text = "Избранное")
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Search.route
        ) {

            composable(Screen.Search.route) {
                SearchScreen(
                    onNavigateToSettings = {
                        navController.navigate(Screen.Settings.route)
                    },
                    onNavigateToRecipeDetail = { recipeId, source ->
                        navController.navigate(Screen.RecipeDetail.createRoute(recipeId, source))
                    }
                )
            }

            composable(Screen.Favourites.route) {

            }

            composable(Screen.Settings.route) {

            }

            composable(Screen.RecipeDetail.route) {
                val recipeId = Screen.RecipeDetail.getRecipeId(it.arguments)
                RecipeDetailsScreen(
                    recipeId = recipeId,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

sealed class Screen(val route: String) {
    data object Search : Screen("search")
    data object Settings : Screen("settings")
    data object Favourites : Screen("favourites")

    data object RecipeDetail : Screen(
        "recipe_details/{recipe_Id}/{source}"
    ) {
        const val ARG_RECIPE_ID = "recipe_Id"

        fun createRoute(
            recipeId: String,
            source: RecipeSource
        ) = "recipe_details/$recipeId/${source.name}"

        fun getRecipeId(arguments: Bundle?): String {
            return arguments?.getString(ARG_RECIPE_ID) ?: "0"
        }
    }
}

enum class RecipeSource {
    RANDOM,
    SEARCH,
    CATEGORY,
    FAVORITES
}
