package com.example.watchmodex.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.watchmodex.screens.HomeScreen
import com.example.watchmodex.screens.MovieDetailScreen

@Composable
fun Navigation() {

    val navController = rememberNavController()

    NavHost(navController = navController , startDestination = Routes.HomeScreenRoutes){


        composable<Routes.HomeScreenRoutes>(){
            HomeScreen(navController = navController)
        }


        composable<Routes.DetailScreenRoutes>(){
            val data = it.toRoute<Routes.DetailScreenRoutes>()
            MovieDetailScreen(onBackClick = {
                navController.popBackStack()
            } , titleId = data.titleId)
        }




    }

}