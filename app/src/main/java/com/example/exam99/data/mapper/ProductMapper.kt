package com.example.exam99.data.mapper

import com.example.exam99.data.dto.ProductDto
import com.example.exam99.domain.model.Product

object ProductMapper {

    private const val BASE_URL = "http://10.0.2.2:8090"
    fun toDomain(dto:ProductDto): Product
    {


        return Product(
            id = dto.id?:"",
            title = dto.title,
            description = dto.description,
            ratingKinoPoisk = dto.ratingKinoPoisk,
            ratingIMDB = dto.ratingIMDB,
            genre = dto.genre,
            country = dto.country,
            director = dto.director


        )
    }
    fun toDomainList(dtos:List<ProductDto>):List<Product>
    {
        return dtos.map { toDomain(it) }
    }
}