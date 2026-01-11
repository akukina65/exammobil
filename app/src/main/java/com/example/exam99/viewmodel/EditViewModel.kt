package com.example.exam99.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.usecase.EditUseCas
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class EditViewModel @Inject constructor(
    private val editUseCas: EditUseCas,
    ownerStateHandle: SavedStateHandle
):ViewModel() {

    private val prodictid = ownerStateHandle.get<String>("id")?:""
    private val _productnameParam = ownerStateHandle.get<String>("title")?:""
    private val _descriptionParam = ownerStateHandle.get<String>("description")?:""


    private val _ratingKinoPoiskParam = ownerStateHandle.get<String>("ratingKinoPoisk")?:""
    private val _ratingIMDBParam = ownerStateHandle.get<String>("ratingIMDB")?:""
    private val _genreParam = ownerStateHandle.get<String>("genre")?:""
    private val _countryParam = ownerStateHandle.get<String>("country")?:""
    private val _directorParam = ownerStateHandle.get<String>("director")?:""

    private val _productname = mutableStateOf(_productnameParam)
    val productname:State<String> = _productname

    private val _description = mutableStateOf(_descriptionParam)
    val description:State<String> = _description



    private val _ratingKinoPoisk = mutableStateOf(_ratingKinoPoiskParam)
    val ratingKinoPoisk:State<String> = _ratingKinoPoisk
    private val _ratingIMDB = mutableStateOf(_ratingIMDBParam)
    val ratingIMDB:State<String> = _ratingIMDB


    private val _genre = mutableStateOf(_genreParam)
    val genre:State<String> = _genre


    private val _country = mutableStateOf(_countryParam)
    val country:State<String> = _country


    private val _director = mutableStateOf(_directorParam)
    val director:State<String> = _director







   private val _loading = mutableStateOf(false)
    val loading:State<Boolean> = _loading

    private val _error = mutableStateOf<String?>(null)
    val error:State<String?> = _error
    private val _isSucces = mutableStateOf(false)
    val isSuccess:State<Boolean> = _isSucces


    fun updateproducctname(name:String)
    {
        _productname.value= name
    }

    fun updatedescription(description:String)
    {
        _description.value= description
    }

    fun updateratingIMDB(ratingIMDB:String)
    {
        _ratingIMDB.value= ratingIMDB
    }




    fun updateyear(ratingKinoPoisk:String)
    {
        _ratingKinoPoisk.value= ratingKinoPoisk
    }


    fun updategenre(genre:String)
    {
        _genre.value= genre
    }

    fun updatecountry(country:String)
    {
        _country.value= country
    }

    fun updatedirector(director:String)
    {
        _director.value= director
    }





    fun updateproduct()
    {
        if(_productname.value.isBlank())
        {
            _error.value = "Ошибка"
        }

        if(_description.value.isBlank())
        {
            _error.value = "Ошибка"
        }

        if(_ratingKinoPoisk.value.isBlank())
        {
            _error.value = "Ошибка"
        }

        _loading.value = true
        _error.value = null
        _isSucces.value = false

        viewModelScope.launch {
            when(val result = editUseCas(id = prodictid, title = _productname.value, description = _description.value, ratingKinoPoisk = _ratingKinoPoisk.value.replace(",",".").toDouble(), ratingIMDB = _ratingIMDB.value.replace(",",".").toDouble(), genre = _genre.value, country = _country.value, director = _director.value ))
            {
                is AuthResult.Success->{
                    _isSucces.value = true

                }
                is AuthResult.Failure->{
                    _error.value = result.e.message?:"Ошибка"
                }
            }
            _loading.value = false
        }
    }


}