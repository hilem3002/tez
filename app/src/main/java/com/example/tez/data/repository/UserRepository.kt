package com.example.tez.data.repository

import com.example.tez.data.api.ApiUserService
import com.example.tez.model.dto.user.UserClientDTO
import com.example.tez.model.dto.user.UserSignInDTO
import com.example.tez.model.dto.user.UserSignUpDTO
import com.example.tez.service.AccessTokenService
import com.example.tez.util.DataUtils.Companion.BEARER
import kotlinx.coroutines.flow.MutableStateFlow

class UserRepository(
    private val apiUserService: ApiUserService,
    private val accessTokenService: AccessTokenService
) {

    private val _userClientDto = MutableStateFlow<UserClientDTO?>(null)
    val userClientDto get() = _userClientDto

    suspend fun signUp(signUpDTO: UserSignUpDTO) {
        val userClientDto = apiUserService.signUp(signUpDTO)
        _userClientDto.value = userClientDto
        accessTokenService.saveCryptedAccessToken(_userClientDto.value)
    }

    suspend fun signIn(signInDTO: UserSignInDTO) {
        val userClientDto = apiUserService.signIn(signInDTO)
        _userClientDto.value = userClientDto;
        accessTokenService.saveCryptedAccessToken(_userClientDto.value)
    }

    suspend fun getUser() {
        val accessToken = accessTokenService.getDecryptedAccessToken() ?: return

        val userClientDto = apiUserService.getUser("$BEARER $accessToken")
        _userClientDto.value = userClientDto
    }

    suspend fun isUserFirstSign() : Boolean {
        val accessToken = accessTokenService.getDecryptedAccessToken()
        return accessToken == null
    }

}


