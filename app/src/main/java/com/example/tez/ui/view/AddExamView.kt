package com.example.tez.ui.view

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tez.ui.page.main.photo.AddExamInfo
import com.example.tez.ui.page.main.photo.exam.PhotoOfExam
import com.example.tez.ui.page.main.photo.exam.PhotoReviewOfExams
import com.example.tez.viewmodel.main.GroupViewmodel

@Composable
fun AddExamView(appController: NavController, groupViewmodel: GroupViewmodel) {

    val controller: NavController = rememberNavController()

    AddExamViewNav(
            controller = controller,
            appController = appController,
            groupViewmodel = groupViewmodel
    )
}

@Composable
fun AddExamViewNav(
        controller: NavController,
        appController: NavController,
        groupViewmodel: GroupViewmodel
) {
    NavHost(
            navController = controller as NavHostController,
            startDestination = Screen.AddExamScreen.AddExamInfo.route,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
    ) {
        composable(Screen.AddExamScreen.AddExamInfo.route) {
            AddExamInfo(
                    controller = controller,
                    appController = appController,
                    groupViewmodel = groupViewmodel
            )
        }
        composable(Screen.AddExamScreen.AddExamOfExams.route) {
            PhotoOfExam(
                    controller = controller,
                    appController = appController,
                    groupViewmodel = groupViewmodel
            )
        }
        composable(Screen.AddExamScreen.AddExamReviewOfExams.route) {
            PhotoReviewOfExams(
                controller = controller,
                appController = appController,
                groupViewmodel = groupViewmodel
            )
        }
    }
}
