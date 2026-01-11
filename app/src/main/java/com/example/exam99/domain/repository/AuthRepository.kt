package com.example.exam99.domain.repository

import com.example.exam99.domain.model.AuthData
import com.example.exam99.domain.model.AuthResult

interface AuthRepository {
    suspend fun login(email:String, password:String):AuthResult<AuthData>
}