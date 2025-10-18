package com.example.a1fit208134260080loongkangyew.data.network

data class ResponseModel(
    val name: String,
    val family: String,
    val nutritions: Nutrition
)

data class Nutrition(
    val calories: Float,
    val fat: Float,
    val sugar: Float,
    val carbohydrates: Float,
    val protein: Float
)
