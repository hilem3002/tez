package com.example.tez.viewmodel.sign

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tez.data.repository.UserRepository
import com.example.tez.model.dto.user.UserSignUpDTO
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class SignUpViewmodel @Inject constructor(
    private val userRepository: UserRepository,
) : ViewModel() {

    var nameSurname by mutableStateOf("")
    var email by mutableStateOf("")
    var username by mutableStateOf("")
    var password by mutableStateOf("")
    var passwordAgain by mutableStateOf("")

    private val _isSignUpSucceed = MutableSharedFlow<Boolean>()
    val isSignUpSucceed get() = _isSignUpSucceed

    var isSignUpProcess by mutableStateOf(false)

    fun onClickSingUp() {
        viewModelScope.launch(Dispatchers.IO) {
            isSignUpProcess = true
            if (isPasswordMatch()) {
                try {
                    userRepository.signUp(UserSignUpDTO(
                        fullName = nameSurname,
                        email = email,
                        username = username,
                        password = password
                    ))
                    _isSignUpSucceed.emit(true)
                } catch (e : Exception) {
                    _isSignUpSucceed.emit(false)
                }
            }
        }
    }

    private fun isPasswordMatch() : Boolean {
        return password == passwordAgain
    }




}