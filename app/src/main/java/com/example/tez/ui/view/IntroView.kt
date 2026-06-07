package com.example.tez.ui.view

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tez.ui.page.intro.IntroBackground

@Composable
fun IntroView(
    appController : NavController,
) {

    val controller : NavController = rememberNavController()

    IntroViewNav(
        controller = controller,
        appController = appController
    )

}

@Composable
fun IntroViewNav(
    controller : NavController,
    appController : NavController
) {
    NavHost(
        navController = controller as NavHostController,
        startDestination = Screen.IntroScreen.IntroBackground.route,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None }
    ) {
        composable(Screen.IntroScreen.IntroBackground.route) {
            IntroBackground(
                appController = appController
            )
        }
    }
}