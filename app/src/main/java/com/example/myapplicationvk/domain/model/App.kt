package com.example.myapplicationvk.domain.model

data class App(
    val id: Int,
    val name: String,
    val description: String,
    val iconRes: Int,      // ID ресурса иконки
    val rating: Double,
    val downloads: String,
    val size: String,
    val category: String
)