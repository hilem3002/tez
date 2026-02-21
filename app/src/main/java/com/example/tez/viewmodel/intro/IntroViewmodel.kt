package com.example.tez.viewmodel.intro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class IntroViewmodel : ViewModel() {

    private var _introStep by mutableIntStateOf(0)
    val introStep get() = _introStep

    fun onClickNext() {
        _introStep++
    }

    fun onClickSkip() {
        TODO()
    }

}