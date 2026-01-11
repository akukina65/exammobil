package com.example.exam99.data.mapper

import com.example.exam99.data.dto.AuthResponseDto
import com.example.exam99.data.dto.ProductDto
import com.example.exam99.domain.model.AuthData
import com.example.exam99.domain.model.AuthUser

object AuthMapper {

    fun toDomain(authResponseDto: AuthResponseDto):AuthData
    {
        return  AuthData(
            accessToken = authResponseDto.token,
            AuthUser(
                id = authResponseDto.record.id,
                email = authResponseDto.record.email
            )
        )
    }
}