package com.example.exam99.data.dto

data class ProductDto(

    val id:String? = null,
    val title: String,
    val description:String,
    val ratingKinoPoisk: Double,
    val ratingIMDB: Double,
    val genre: String,
    val country: String,
    val director: String
)
