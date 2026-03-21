package com.example.myapplicationvk.domain.repository

import com.example.myapplicationvk.domain.model.App

interface AppRepository {
    suspend fun getApps(): List<App>
    suspend fun getAppById(id: Int): App?
}