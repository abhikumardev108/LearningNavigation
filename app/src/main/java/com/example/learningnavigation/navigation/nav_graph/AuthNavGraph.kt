package com.example.learningnavigation.navigation.nav_graph

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.learningnavigation.navigation.AUTHENTICATION_ROUTE
import com.example.learningnavigation.navigation.Screen
import com.example.learningnavigation.screens.LoginScreen
import com.example.learningnavigation.screens.SignUpScreen



fun NavGraphBuilder.authNavGraph(navHostController: NavHostController) {


    navigation(
        startDestination = Screen.LoginScreen.route,
        route = AUTHENTICATION_ROUTE
    ) {
        composable(route = Screen.LoginScreen.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(200)
                )
            }
        ) {
            LoginScreen(navHostController = navHostController)
        }

        composable(route = Screen.SignUpScreen.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(200)
                )
            }
        ) {
            SignUpScreen(navHostController = navHostController)
        }
    }

}