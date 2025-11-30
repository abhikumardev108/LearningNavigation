package com.example.learningnavigation.navigation


const val DETAIL_ARGUMENT_KEY = "Id"
const val DETAIL_ARGUMENT_KEY2 = "name"


const val AUTHENTICATION_ROUTE = "authentication"
const val ROOT_ROUTE = "route"
const val HOME_ROUTE = "home"




sealed class Screen(val route: String) {

    data object HomeScreen: Screen(route = "home_screen")

    data object DetailsScreen: Screen(route = "details_screen?id={id}") {

        fun passId(id: Int = 0): String {
            return "details_screen?id=$id"
        }


        // we can use required argument like this.

//    data object DetailsScreen: Screen(route = "details_screen/{$DETAIL_ARGUMENT_KEY}/{$DETAIL_ARGUMENT_KEY2}") {
//        fun passId(id: Int) : String {
//            return "details_screen/$id"
//        }

//        fun passNameAndId(id: Int, name: String): String {
//            return "details_screen/$id/$name"
//        }

    }


    data object LoginScreen: Screen(route = "login_screen")

    data object SignUpScreen: Screen(route = "signup_screen")



}