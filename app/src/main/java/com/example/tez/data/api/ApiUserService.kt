package com.example.tez.data.api

import com.example.tez.model.dto.user.UserClientDTO
import com.example.tez.model.dto.user.UserSignInDTO
import com.example.tez.model.dto.user.UserSignUpDTO
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiUserService {

    @POST("auth/signUp")
    suspend fun signUp(@Body userSignUpDto: UserSignUpDTO) : UserClientDTO

    @POST("auth/signIn")
    suspend fun signIn(@Body userSignInDto: UserSignInDTO) : UserClientDTO

    @GET("auth/user")
    suspend fun getUser(@Header("Authorization") accessToken : String) : UserClientDTO
}