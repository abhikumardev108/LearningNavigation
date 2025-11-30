package com.example.learningnavigation.navigation.nav_graph


import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.learningnavigation.navigation.HOME_ROUTE
import com.example.learningnavigation.navigation.Screen
import com.example.learningnavigation.screens.DetailsScreen
import com.example.learningnavigation.screens.HomeScreen


fun NavGraphBuilder.homeNavGraph(navHostController: NavHostController) {


    navigation(
        startDestination = Screen.HomeScreen.route,
        route = HOME_ROUTE
    ) {
        composable(
            route = Screen.HomeScreen.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(200)
                )
            }
        ) {
            HomeScreen(navHostController = navHostController)
        }

        composable(
            route = Screen.DetailsScreen.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(200)
                )
            }
        ) {
            DetailsScreen(navHostController = navHostController)
        }
    }

}