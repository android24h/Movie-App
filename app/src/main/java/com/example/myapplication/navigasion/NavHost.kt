package com.example.myapplication.navigasion

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.screens.BannerScreen
import com.example.myapplication.screens.DetailScreen
import com.example.myapplication.screens.HomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Banner") {

        composable(route = "Banner") {
            BannerScreen(navController = navController)
        }

        composable("Home") {
            HomeScreen(navController = navController)
        }

        composable(route = "Detail/{id}",

            arguments = listOf(
                navArgument(name = "id") {
                    type = NavType.IntType
                }
            )
        ) {dataArgument->
            dataArgument.arguments?.getInt("id").let { data->
                DetailScreen(id=data)

            }
        }
    }

}