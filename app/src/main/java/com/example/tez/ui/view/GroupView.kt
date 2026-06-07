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
import com.example.tez.ui.page.main.group.GroupDetails
import com.example.tez.ui.page.main.group.GroupReview
import com.example.tez.viewmodel.main.GroupViewmodel

@Composable
fun GroupView(
    appController : NavController,
    groupViewmodel : GroupViewmodel
) {

    val controller : NavController = rememberNavController()

    GroupViewNav(
        controller = controller,
        appController = appController,
        groupViewmodel = groupViewmodel
    )

}

@Composable
fun GroupViewNav(
    controller : NavController,
    appController : NavController,
    groupViewmodel: GroupViewmodel
) {
    NavHost(
        navController = controller as NavHostController,
        startDestination = Screen.GroupScreen.GroupReview.route,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None }
    ) {
        composable(Screen.GroupScreen.GroupReview.route) {
            GroupReview(
                controller = controller,
                appController = appController,
                groupViewmodel = groupViewmodel
            )
        }
        composable(Screen.GroupScreen.GroupDetails.route) {
            GroupDetails(
                controller = controller,
                appController = appController,
                groupViewmodel = groupViewmodel
            )
        }
        composable(Screen.GroupScreen.AddExamScreen.route) {
            AddExamView(
                appController = controller,
                groupViewmodel = groupViewmodel
            )
        }
    }
}