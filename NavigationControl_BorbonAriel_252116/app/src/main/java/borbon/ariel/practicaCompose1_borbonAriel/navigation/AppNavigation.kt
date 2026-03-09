package borbon.ariel.practicaCompose1_borbonAriel.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import borbon.ariel.practicaCompose1_borbonAriel.ui.screens.FilmsScreen
import borbon.ariel.practicaCompose1_borbonAriel.ui.screens.LoginScreen


@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.LOGIN_SCREEN){
        composable(Routes.LOGIN_SCREEN){
            LoginScreen(onLogginSuccess = { navController.navigate(Routes.FILMS_SCREEN)})
        }
        composable(Routes.FILMS_SCREEN) {
            FilmsScreen()
        }
    }
}

object Routes{
    const val LOGIN_SCREEN = "login"
    const val FILMS_SCREEN = "list"
}