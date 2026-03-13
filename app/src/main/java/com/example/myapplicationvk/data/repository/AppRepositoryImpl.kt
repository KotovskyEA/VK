package com.example.myapplicationvk.data.repository

import com.example.myapplicationvk.data.datasource.MockDataSource
import com.example.myapplicationvk.data.mapper.toDomain
import com.example.myapplicationvk.domain.model.App
import com.example.myapplicationvk.domain.repository.AppRepository
import kotlinx.coroutines.delay

class AppRepositoryImpl : AppRepository {
    override suspend fun getApps(): List<App> {
        delay(1000) // имитация загрузки
        return MockDataSource.appListDto.map { it.toDomain() }
    }

    override suspend fun getAppById(id: Int): App? {
        return MockDataSource.appListDto.find { it.id == id }?.toDomain()
    }
}