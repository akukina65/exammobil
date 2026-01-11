package com.example.exam99.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.usecase.CreateUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class CreateViweModel @Inject constructor(
    private val createUseCase: CreateUseCase
):ViewModel() {

    private val _productname = mutableStateOf("")
    val productname:State<String> = _productname

    private val _description = mutableStateOf("")
    val desciption:State<String> = _description

    private val _ratingKinoPoisk = mutableStateOf("")
    val ratingKinoPoisk:State<String> = _ratingKinoPoisk
    private val _ratingIMDB = mutableStateOf("")
    val ratingIMDB:State<String> = _ratingIMDB
    private val _genre = mutableStateOf("")
    val genre:State<String> = _genre
    private val _country = mutableStateOf("")
    val country:State<String> = _country

    private val _director = mutableStateOf("")
    val director:State<String> = _director

    private val _loading = mutableStateOf(false)
    val loading:State<Boolean> = _loading

    private val _error = mutableStateOf<String?>(null)
    val error:State<String?> = _error

    private val _isSuccess = mutableStateOf(false)
    val isSuccess:State<Boolean> = _isSuccess


    fun updateproductname(name:String)
    {
        _productname.value = name
    }

    fun updatedescription(description:String)
    {
        _description.value = description
    }

    fun updateyear(year:String)
    {
        _ratingKinoPoisk.value = year
    }

    fun updatePoisMD(ratingIMDB:String)
    {
        _ratingIMDB.value = ratingIMDB
    }
    fun updategenre(genre:String)
    {
        _genre.value = genre
    }
    fun updatecountry(country:String)
    {
        _country.value = country
    }

    fun updatecdirector(director:String)
    {
        _director.value = director
    }

    fun createProduct()
    {
        if(_productname.value.isBlank())
        {
            _error.value = "Ошибка"
            return
        }

        if(_description.value.isBlank())
        {
            _error.value = "Ошибка"
            return
        }

        if(_ratingKinoPoisk.value.isBlank())
        {
            _error.value = "Ошибка"
            return
        }
        if(_ratingIMDB.value.isBlank())
        {
            _error.value = "Ошибка"
            return
        }
        _loading.value = true
        _error.value = null
        _isSuccess.value = false
        viewModelScope.launch {


            when(val result = createUseCase(title = _productname.value, description = _description.value, ratingKinoPoisk = _ratingKinoPoisk.value.replace(",",".").toDouble(), ratingIMDB = _ratingIMDB.value.replace(",",".").toDouble(), genre = _genre.value, country = _country.value, director = _director.value))
            {
                is AuthResult.Success->{
                    _isSuccess.value = true
                }
                is AuthResult.Failure->{
                    _error.value = result.e.message?:"Ошибка"
                }
            }
            _loading.value = false

        }
    }
}