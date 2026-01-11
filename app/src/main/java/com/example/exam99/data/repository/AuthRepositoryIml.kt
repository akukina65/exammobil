package com.example.exam99.data.repository

import com.example.exam99.data.dto.LoginRequstDto
import com.example.exam99.data.mapper.AuthMapper
import com.example.exam99.data.remote.AuthApi
import com.example.exam99.domain.model.AuthData
import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryIml @Inject constructor(
    private val authApi: AuthApi
):AuthRepository {
    override suspend fun login(email: String, password: String): AuthResult<AuthData> {
        return try {
            val requset = LoginRequstDto(email,password)
            val response = authApi.login(requset)
            if(!response.isSuccessful)
            {
               return AuthResult.Failure(Exception("Ошибка"))
            }
            val products = response.body()?:return AuthResult.Failure(Exception("пустой ответ"))
            AuthResult.Success(AuthMapper.toDomain(products))

        }
        catch (e:Exception)
        {
            AuthResult.Failure(e)
        }
    }
}