package com.example.tez.ui.view

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tez.viewmodel.main.GroupViewmodel

@Composable
fun MainView(
    appController : NavController,
    groupViewmodel : GroupViewmodel = hiltViewModel()
) {

    val controller : NavController = rememberNavController()

    MainViewNav(
        controller = controller,
        appController = appController,
        groupViewmodel = groupViewmodel
    )

}

@Composable
fun MainViewNav(
    controller : NavController,
    appController : NavController,
    groupViewmodel: GroupViewmodel
) {
    NavHost(
        navController = controller as NavHostController,
        startDestination = Screen.MainScreen.HomeScreen.route,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None }
    ) {
        composable(Screen.MainScreen.HomeScreen.route) {
            HomeView(
                appController = controller,
                groupViewmodel = groupViewmodel
            )
        }
        composable(Screen.MainScreen.GroupScreen.route) {
            GroupView(
                appController = controller,
                groupViewmodel = groupViewmodel
            )
        }
    }
}