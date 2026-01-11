package com.example.exam99.domain.usecase

import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.model.Product
import com.example.exam99.domain.repository.ProductRepository
import javax.inject.Inject

class EditUseCas @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke(id:String, title: String,
                                description: String,
                                ratingKinoPoisk: Double,
                                ratingIMDB: Double,
                                genre: String,
                                country: String,
                                director: String):AuthResult<Product>
    {
        return productRepository.updateProduct(id,title,description,ratingKinoPoisk,ratingIMDB,genre,country,director)
    }
}