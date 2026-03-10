package borbon.ariel.practicaCompose1_borbonAriel.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import borbon.ariel.practicaCompose1_borbonAriel.ui.screens.DetailsScreen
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
            FilmsScreen(onFilmClick = { id ->
                navController.navigate("details/$id")
            })
        }

        composable(
            route = Routes.DETAILS_SCREEN,
            arguments = listOf(navArgument("filmId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("filmId") ?: 0
            DetailsScreen(filmId = id)
        }
    }
}

object Routes{
    const val LOGIN_SCREEN = "login"
    const val FILMS_SCREEN = "list"
    const val DETAILS_SCREEN = "details/{filmId}"
}