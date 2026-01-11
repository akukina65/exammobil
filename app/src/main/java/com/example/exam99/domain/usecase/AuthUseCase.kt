package com.example.exam99.domain.usecase

import com.example.exam99.domain.model.AuthData
import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.repository.AuthRepository
import javax.inject.Inject

class AuthUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email:String, password:String):AuthResult<AuthData>
    {
        return authRepository.login(email,password)
    }
}