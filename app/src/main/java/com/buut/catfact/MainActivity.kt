package com.buut.catfact

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.buut.catfact.ui.theme.CatfactTheme
import com.buut.catfact.ui.view.fact.FactScreen
import com.buut.catfact.ui.view.fav.FavScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CatfactTheme {
                AppScreen()
            }
        }
    }
}

@Composable
fun AppScreen() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "fact"
    ) {
        composable(route = "fact") {
            FactScreen(navigateToFavs = { navController.navigate("fav") })
        }

        composable(route = "fav") {
            FavScreen(onBackClick = { navController.popBackStack() })
        }
    }
}