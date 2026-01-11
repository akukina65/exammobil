package com.example.exam99.data.remote

import com.example.exam99.data.dto.ProductDto
import com.example.exam99.data.dto.ProductResponse
import com.example.exam99.domain.model.Product
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ProductApi {
    @GET ("/api/collections/movies/records")

    suspend fun getProduct():Response<ProductResponse>
    @POST("/api/collections/movies/records")
    suspend fun createProduct(@Body productDto: ProductDto):Response<ProductDto>

    @PATCH ("/api/collections/movies/records/{id}")
    suspend fun updateProduct(@Path ("id") id:String, @Body productDto: ProductDto):Response<ProductDto>




}