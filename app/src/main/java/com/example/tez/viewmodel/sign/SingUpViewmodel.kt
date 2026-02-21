package com.example.tez.viewmodel.sign

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SingUpViewmodel : ViewModel() {

    var nameSurname by mutableStateOf("")
    var email by mutableStateOf("")
    var username by mutableStateOf("")
    var password by mutableStateOf("")
    var passwordAgain by mutableStateOf("")

    fun onClickSingUp() {
        viewModelScope.launch(Dispatchers.IO) {
            TODO()
        }
    }

    fun omClickSingIn() {
        TODO()
    }

}