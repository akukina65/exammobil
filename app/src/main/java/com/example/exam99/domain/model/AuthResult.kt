package com.example.exam99.domain.model

sealed class AuthResult<out T> {

    data class Success<out T>(val data:T): AuthResult<T>()
    data class Failure(val e:Exception): AuthResult<Nothing>()
}