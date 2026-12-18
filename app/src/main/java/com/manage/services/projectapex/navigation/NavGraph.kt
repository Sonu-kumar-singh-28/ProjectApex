package com.manage.services.projectapex.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.manage.services.projectapex.ui.components.BottomNavBar
import com.manage.services.projectapex.ui.screens.HomeScreen
import com.manage.services.projectapex.ui.screens.MoviesScreen
import com.manage.services.projectapex.ui.screens.ProfileScreen
import com.manage.services.projectapex.ui.screens.ReelsScreen

@Composable
fun NavGraph(){

    val  navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavBar(navController)
        }
    ){
        innerPadding->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ){
            composable("home") {
                HomeScreen()
            }

            composable("profile") {
                ProfileScreen()
            }

            composable("reels") {
                ReelsScreen()
            }

            composable("movie") {
                MoviesScreen()
            }
        }
    }
}