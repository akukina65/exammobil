package com.example.exam99.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.exam99.domain.model.AuthData
import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.usecase.AuthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authUseCase: AuthUseCase
):ViewModel() {

    private val _authdata = mutableStateOf<AuthData?>(null)
    val authdata:State<AuthData?> = _authdata

    private val _loading = mutableStateOf(false)
    val loading:State<Boolean> = _loading

    private val _error = mutableStateOf<String?>(null)
    val error:State<String?> = _error

    fun login(email:String, password:String)
    {
        if(email.isBlank()||password.isBlank())
        {
            _error.value = "заполните поля"
        }
        _loading.value = true
        _error.value = null

        viewModelScope.launch {
            when(val result = authUseCase(email,password))
            {
                is AuthResult.Success->{
                    _authdata.value = result.data
                    _error.value = null
                }
                is AuthResult.Failure->{
                    _error.value = result.e.message?:"Ошибка"
                    _authdata.value = null
                }
            }
            _loading.value = false
        }

    }
}