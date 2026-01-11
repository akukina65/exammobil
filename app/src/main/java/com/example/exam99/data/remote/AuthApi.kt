package com.example.exam99.data.remote

import com.example.exam99.data.dto.AuthResponseDto
import com.example.exam99.data.dto.LoginRequstDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("/api/collections/users/auth-with-password")
    suspend fun login(@Body loginRequstDto: LoginRequstDto):Response<AuthResponseDto>
}