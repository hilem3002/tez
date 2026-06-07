package com.example.tez.ui.view

sealed class Screen(val route: String) {

    sealed class IntroScreen(route : String) : Screen(route) {
        object IntroBackground : IntroScreen("IntroBackground")
    }

    sealed class SignScreen(route : String) : Screen(route) {
        object SignIn : SignScreen("SignIn")
        object SignUp : SignScreen("SignUp")
    }

    sealed class GroupScreen(route : String) : Screen(route) {
        object GroupDetails : GroupScreen("GroupDetails")
        object GroupReview : GroupScreen("GroupReview")
        object AddExamScreen : GroupScreen("AddExamScreen")
    }

    sealed class AddExamScreen(route : String) : Screen(route) {
        object AddExamReviewOfExams : AddExamScreen("PhotoReviewOfExams")
        object AddExamOfExams : AddExamScreen("PhotoOfExams")
        object AddExamInfo : AddExamScreen("AddExamInfo")
    }

    sealed class MainScreen(route : String) : Screen(route) {
        object GroupScreen : MainScreen("GroupScreen")
        object HomeScreen : MainScreen("HomeScreen")
    }

    sealed class HomeScreen(route : String) : Screen(route) {
        object Home : HomeScreen("Home")
        object AddGroupInfo : HomeScreen("AddGroupInfo")
        object PhotoOfAnswers : HomeScreen("PhotoOfAnswers")
        object PhotoReviewOfAnswers : HomeScreen("PhotoReviewOfAnswers")
    }

    sealed class AppScreen(route : String) : Screen(route) {
        object IntroScreen : AppScreen("IntroScreen")
        object SignScreen : AppScreen("SignScreen")
        object MainScreen : AppScreen("MainScreen")
    }
}



