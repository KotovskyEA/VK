package com.example.myapplicationvk.data.dto

data class AppDto(
    val id: Int,
    val name: String,
    val description: String,
    val iconRes: Int,
    val rating: Double,
    val downloads: String,
    val size: String,
    val category: String
)