package com.example.exam99.domain.model

data class Product(
    val id:String,
    val title: String,
    val description:String,
    val ratingKinoPoisk: Double,
    val ratingIMDB: Double,
    val genre: String,
    val country: String,
    val director: String

)
