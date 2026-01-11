package com.example.exam99.data.repository

import com.example.exam99.data.dto.ProductDto
import com.example.exam99.data.mapper.ProductMapper
import com.example.exam99.data.remote.ProductApi
import com.example.exam99.domain.model.AuthResult
import com.example.exam99.domain.model.Product
import com.example.exam99.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryIml @Inject constructor(
    private val productApi: ProductApi
): ProductRepository {

    override suspend fun getProduct(): AuthResult<List<Product>> {
        return try {

            val requst = productApi.getProduct()
            if (requst.isSuccessful)
            {
                val result = requst.body()?.items
                val products = if(result!=null)
                {
                    ProductMapper.toDomainList(result)
                }
                else{
                    emptyList()
                }
                AuthResult.Success(products)
            }
            else{
                AuthResult.Failure(Exception("Ошибка"))
            }
        }
        catch (e:Exception)
        {
            AuthResult.Failure(e)
        }
    }

    override suspend fun createProduct(
        title: String,
        description: String,
        ratingKinoPoisk: Double,
        ratingIMDB: Double,
        genre: String,
        country: String,
        director: String
    ): AuthResult<Product> {
        return try {
            val request = ProductDto(title = title, description = description, ratingKinoPoisk = ratingKinoPoisk, ratingIMDB = ratingIMDB, genre = genre, country = country, director = director)
            val result = productApi.createProduct(request)
            if(result.isSuccessful)
            {
                val products = result.body()?.let { ProductMapper.toDomain(it) }

                if(products!=null)
                {
                    AuthResult.Success(products)
                }
                else{
                    AuthResult.Failure(Exception("Ошибка"))
                }
            }
            else{
                AuthResult.Failure(Exception("Ошибка"))
            }
        }
        catch (e:Exception)
        {
            AuthResult.Failure(e)
        }
    }


    override suspend fun updateProduct(
        id: String,
        title: String,
        description: String,
        ratingKinoPoisk: Double,
        ratingIMDB: Double,
        genre: String,
        country: String,
        director: String
    ): AuthResult<Product> {
        return try {
            val requst = ProductDto( title = title, description = description, ratingKinoPoisk = ratingKinoPoisk, ratingIMDB = ratingIMDB, genre = genre, country = country, director = director)
            val result = productApi.updateProduct(id, requst)
            if(result.isSuccessful)
            {
                val products = result.body()?.let { ProductMapper.toDomain(it) }
                if(products!=null)
                {
                    AuthResult.Success(products)
                }
                else{
                    AuthResult.Failure(Exception("Ошибка"))
                }
            }
            else{
                AuthResult.Failure(Exception("Ошибка"))
            }
        }
        catch (e:Exception)
        {
            AuthResult.Failure(e)
        }
    }

}