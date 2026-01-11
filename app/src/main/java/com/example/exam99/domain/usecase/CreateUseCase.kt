package com.example.exam99.domain.usecase

import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.model.Product
import com.example.exam99.domain.repository.ProductRepository
import javax.inject.Inject

class CreateUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke( title: String,
                                 description: String,
                                 ratingKinoPoisk: Double,
                                 ratingIMDB: Double,
                                 genre: String,
                                 country: String,
                                 director: String):AuthResult<Product>
    {
       return productRepository.createProduct(title,description,ratingKinoPoisk,ratingIMDB,genre,country,director)
    }
}