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
import com.example.tez.ui.page.main.home.AddGroupInfo
import com.example.tez.ui.page.main.home.Home
import com.example.tez.ui.page.main.photo.answer.PhotoOfAnswers
import com.example.tez.ui.page.main.photo.answer.PhotoReviewOfAnswers
import com.example.tez.viewmodel.main.GroupViewmodel
import com.example.tez.viewmodel.main.HomeViewmodel

@Composable
fun HomeView(
    appController : NavController,
    groupViewmodel : GroupViewmodel,
    homeViewModel: HomeViewmodel = hiltViewModel()
) {

    val controller : NavController = rememberNavController()

    HomeViewNav(
        appController = appController,
        controller = controller,
        homeViewModel = homeViewModel,
        groupViewmodel = groupViewmodel
    )

}

@Composable
fun HomeViewNav(
    appController : NavController,
    controller : NavController,
    homeViewModel: HomeViewmodel,
    groupViewmodel: GroupViewmodel
) {
    NavHost(
        navController = controller as NavHostController,
        startDestination = Screen.HomeScreen.Home.route,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None }
    ) {
        composable(Screen.HomeScreen.Home.route) {
            Home(
                homeViewmodel = homeViewModel,
                appController = appController,
                groupViewmodel = groupViewmodel,
                controller = controller
            )
        }
        composable(Screen.HomeScreen.AddGroupInfo.route) {
            AddGroupInfo(
                appController = appController,
                controller = controller,
                homeViewmodel = homeViewModel
            )
        }
        composable(Screen.HomeScreen.PhotoOfAnswers.route) {
            PhotoOfAnswers(
                appController = appController,
                controller = controller,
                homeViewmodel = homeViewModel
            )
        }
        composable(Screen.HomeScreen.PhotoReviewOfAnswers.route) {
            PhotoReviewOfAnswers(
                appController = appController,
                controller = controller,
                homeViewmodel = homeViewModel
            )
        }
    }
}