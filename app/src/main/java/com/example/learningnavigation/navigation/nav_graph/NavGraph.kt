package com.example.learningnavigation.navigation.nav_graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.learningnavigation.navigation.HOME_ROUTE
import com.example.learningnavigation.navigation.ROOT_ROUTE


@Composable
fun NavGraph(navHostController: NavHostController) {

    NavHost(navController = navHostController, startDestination = HOME_ROUTE, route = ROOT_ROUTE) {


        /*
        composable(
            route = Screen.DetailsScreen.route,
            arguments = listOf(
                navArgument(DETAIL_ARGUMENT_KEY) {
                    type = NavType.IntType
                    defaultValue = 0    // this is for optional argument only. not needed in case of required arguments.
                },


//                navArgument(DETAIL_ARGUMENT_KEY2) {
//                    type = NavType.StringType
//                }
            )

        ) {
//            Log.d("Args", it.arguments?.getInt(DETAIL_ARGUMENT_KEY).toString())
//            Log.d("Args", it.arguments?.getString(DETAIL_ARGUMENT_KEY2).toString())

            DetailsScreen(navHostController = navHostController)
        }


         */


        homeNavGraph(navHostController = navHostController)

        authNavGraph(navHostController = navHostController)

    }
}