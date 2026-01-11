package com.example.exam99.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.model.Product
import com.example.exam99.domain.usecase.GwtUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class ProductViewModel @Inject constructor(
    private val gwtUseCase: GwtUseCase
):ViewModel() {

    private  val _product = mutableStateOf<List<Product>>(emptyList())
    val product = _product

    private val _filter = mutableStateOf<List<Product>>(emptyList())
    val filter = _filter

    private val _loading = mutableStateOf(false)
    val loading = _loading

    private val _error = mutableStateOf<String?>(null)
    val error  = _error

    private val _isSucces = mutableStateOf(false)
    val isSuccess = _isSucces

    private val _serchText = mutableStateOf("")
    val serchText = _serchText


    fun loadProduct()
    {
        _loading.value = true
        _error.value = null

        viewModelScope.launch {
            when(val result = gwtUseCase())
            {
                is AuthResult.Success->{
                    _product.value = result.data
                    applyfilter(_serchText.value)
                }
                is AuthResult.Failure->{
                    _error.value = null
                }
            }
            _loading.value = false
        }
    }

    fun applyfilter(query:String)
    {
        if(query.isBlank())
        {
            _filter.value = _product.value
        }
        else{
            _filter.value = _product.value.filter {
                pro-> pro.title.contains(query, ignoreCase = true)
            }
        }
    }

    fun update(query: String)
    {
        _serchText.value = query
        applyfilter(query)
    }
}