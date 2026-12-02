package com.example.globalnews.presentation.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.globalnews.presentation.screen.login.LoginScreen
import com.example.globalnews.presentation.screen.main.MainScreen
import com.example.globalnews.presentation.screen.register.RegisterScreen
import kotlinx.serialization.Serializable


@Serializable
sealed interface Screen {

    @Serializable
    data object Login: Screen

    @Serializable
    data object Register: Screen

    @Serializable
    data object Main: Screen
}


@Composable
fun MainNav(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navHostController,
        startDestination = Screen.Login,
    ){
        composable<Screen.Login> {
            LoginScreen(
                onNavigateTo = { screen ->
                    navHostController.navigate(screen) {
                        if (screen == Screen.Main) {
                            popUpTo<Screen.Login> { inclusive = true }
                        }
                    }
                }
            )
        }
        composable<Screen.Register> {
            RegisterScreen(
                onNavigateTo = { screen ->
                    navHostController.navigate(screen) {
                        if (screen == Screen.Main) {
                            popUpTo<Screen.Login> { inclusive = true }
                        }
                    }
                }
            )
        }
        composable<Screen.Main> {
            MainScreen(
                onNavigateTo = { screen -> navHostController.navigate(screen) }
            )
        }
    }
}
