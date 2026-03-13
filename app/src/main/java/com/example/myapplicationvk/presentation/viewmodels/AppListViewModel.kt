package com.example.myapplicationvk.presentation.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplicationvk.domain.model.App
import com.example.myapplicationvk.domain.repository.AppRepository
import kotlinx.coroutines.launch

class AppListViewModel(
    private val repository: AppRepository
) : ViewModel() {

    private val _apps = mutableStateOf<List<App>>(emptyList())
    val apps: State<List<App>> = _apps

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _showSnackbar = mutableStateOf(false)
    val showSnackbar: State<Boolean> = _showSnackbar

    private val _snackbarMessage = mutableStateOf("")
    val snackbarMessage: State<String> = _snackbarMessage

    init {
        loadApps()
    }

    fun loadApps() {
        viewModelScope.launch {
            _isLoading.value = true
            _apps.value = repository.getApps()
            _isLoading.value = false
        }
    }

    fun onLogoClick() {
        _snackbarMessage.value = "Добро пожаловать в RuStore!"
        _showSnackbar.value = true
    }

    fun onSnackbarShown() {
        _showSnackbar.value = false
        _snackbarMessage.value = ""
    }

    // Получение приложения по ID (может использовать уже загруженный список)
    fun getAppById(id: Int): App? = _apps.value.find { it.id == id }
}