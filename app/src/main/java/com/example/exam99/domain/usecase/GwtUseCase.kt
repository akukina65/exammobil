package com.example.exam99.domain.usecase

import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.model.Product
import com.example.exam99.domain.repository.ProductRepository
import javax.inject.Inject

class GwtUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke():AuthResult<List<Product>>
    {
        return productRepository.getProduct()
    }
}