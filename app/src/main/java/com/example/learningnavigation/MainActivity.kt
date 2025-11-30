package com.example.learningnavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.learningnavigation.navigation.nav_graph.NavGraph
import com.example.learningnavigation.ui.theme.LearningNavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningNavigationTheme {


                val navHostController = rememberNavController()
                NavGraph(navHostController = navHostController)


            }
        }
    }
}
