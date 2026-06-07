package com.example.tez.ui.view

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tez.viewmodel.AppViewmodel

@Composable
fun AppView(
    appViewmodel: AppViewmodel = hiltViewModel()
) {

    val controller : NavController = rememberNavController()

    val isFirstSign = appViewmodel.isUserFirstSign.collectAsState().value
    val isSigned = appViewmodel.isUserSignActive.collectAsState().value
    val isDecided = appViewmodel.isScreenDecided.collectAsState().value

    // looking for user's sign state
    lateinit var startDestination : String
    if (isFirstSign) {
        startDestination = Screen.AppScreen.IntroScreen.route
    }
    else if (isSigned) {
        startDestination = Screen.AppScreen.MainScreen.route
    }
    else {
        startDestination = Screen.AppScreen.SignScreen.route
    }

    if (isDecided) {
        AppViewNav(
            controller = controller,
            startDestination = startDestination
        )
    }

}

@Composable
fun AppViewNav(
    controller : NavController,
    startDestination : String
) {
    NavHost(
        navController = controller as NavHostController,
        startDestination = startDestination,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None }
    ) {
        composable(Screen.AppScreen.IntroScreen.route) {
            IntroView(
                appController = controller
            )
        }
        composable(Screen.AppScreen.SignScreen.route) {
            SignView(
                appController = controller
            )
        }
        composable(Screen.AppScreen.MainScreen.route) {
            MainView(
                appController = controller
            )
        }
    }
}