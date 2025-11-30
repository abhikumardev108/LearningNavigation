package com.example.learningnavigation.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.learningnavigation.navigation.HOME_ROUTE
import com.example.learningnavigation.navigation.Screen
import java.nio.file.WatchEvent


@Composable
fun LoginScreen(navHostController: NavHostController) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.LightGray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            "Login Screen",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Red,
            modifier = Modifier
                .clickable {
                    navHostController.navigate(Screen.SignUpScreen.route)
                }
        )

        Spacer(modifier = Modifier.height(100.dp))

        Text(
            "Go Back",
            fontSize = 20.sp,
            fontWeight = FontWeight.Normal,
            color = Color.Black,
            modifier = Modifier
                .clickable {
                    navHostController.navigate(HOME_ROUTE) {
                        popUpTo(HOME_ROUTE)
                    }
                }
        )
    }
}