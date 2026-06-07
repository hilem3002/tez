package com.example.tez.viewmodel.sign

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tez.data.repository.UserRepository
import com.example.tez.model.dto.user.UserSignInDTO
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class SignInViewmodel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {
    var usernameOrEmail by mutableStateOf("")
    var password by mutableStateOf("")

    private val _isSignInSucceed = MutableSharedFlow<Boolean>()
    val isSignInSucceed get() = _isSignInSucceed

    var isSignInProcess by mutableStateOf(false)

    fun onClickSingIn() {
        viewModelScope.launch(Dispatchers.IO) {
            isSignInProcess = true
            try {
                userRepository.signIn(UserSignInDTO(
                    usernameOrEmail = usernameOrEmail,
                    password = password
                ))
                _isSignInSucceed.emit(true)
            } catch (e: Exception) {
                _isSignInSucceed.emit(false)
            }
        }
    }

}