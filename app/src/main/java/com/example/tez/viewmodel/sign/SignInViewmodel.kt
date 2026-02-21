package com.example.tez.viewmodel.sign

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SignInViewmodel : ViewModel() {
    var usernameOrEmail by mutableStateOf("")
    var password by mutableStateOf("")

    fun onClickSingIn() {
        viewModelScope.launch(Dispatchers.IO) {
            TODO()
        }
    }

    fun onClickSignUp() {
        TODO()
    }
}