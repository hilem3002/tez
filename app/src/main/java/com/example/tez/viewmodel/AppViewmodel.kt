package com.example.tez.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tez.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlin.math.sign

@HiltViewModel
class AppViewmodel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel(){

    private val _isUserSignActive = MutableStateFlow(false)
    val isUserSignActive get() = _isUserSignActive

    private val _isUserFirstSign = MutableStateFlow(false)
    val isUserFirstSign get() = _isUserFirstSign

    private val _isScreenDecided = MutableStateFlow<Boolean>(false)
    val isScreenDecided get() = _isScreenDecided


    init {
        viewModelScope.launch(Dispatchers.IO) {
            _isUserFirstSign.emit(userRepository.isUserFirstSign())
            _isUserFirstSign.collect { sign ->
                if (!sign) {
                    try {
                        userRepository.getUser()
                        _isUserSignActive.emit(true)
                    } catch (e: Exception) {
                        _isUserSignActive.emit(false)
                    }
                }
                _isScreenDecided.emit(true)
            }
        }
    }

}