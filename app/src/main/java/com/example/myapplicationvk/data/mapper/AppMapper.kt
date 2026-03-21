package com.example.myapplicationvk.data.mapper

import com.example.myapplicationvk.data.dto.AppDto
import com.example.myapplicationvk.domain.model.App

fun AppDto.toDomain(): App = App(
    id = id,
    name = name,
    description = description,
    iconRes = iconRes,
    rating = rating,
    downloads = downloads,
    size = size,
    category = category
)