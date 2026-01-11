package com.example.exam99.domain.repository

import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.model.Product

interface ProductRepository {

    suspend fun getProduct(): AuthResult<List<Product>>
   suspend fun createProduct(title:String, description:String, ratingKinoPoisk: Double, ratingIMDB: Double, genre: String,country: String,director: String):AuthResult<Product>

    suspend fun updateProduct(id:String, title:String, description:String, ratingKinoPoisk: Double, ratingIMDB: Double, genre: String,country: String,director: String):AuthResult<Product>

}