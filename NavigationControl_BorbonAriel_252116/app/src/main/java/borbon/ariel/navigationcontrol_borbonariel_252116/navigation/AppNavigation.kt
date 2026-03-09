package borbon.ariel.navigationcontrol_borbonariel_252116.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import borbon.ariel.navigationcontrol_borbonariel_252116.ui.screens.ListScreen
import borbon.ariel.navigationcontrol_borbonariel_252116.ui.screens.LoginScreen


@Composable
fun AppNavigation(){

    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login"){
        composable("login") {
            LoginScreen(navController.navigate("list"))
        }

        composable ("list") {
            ListScreen(navController.navigate("list"))
        }


    }


}