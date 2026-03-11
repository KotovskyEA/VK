package com.example.myapplicationvk.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplicationvk.models.AppModel
import com.example.myapplicationvk.models.MockData
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AppListViewModel : ViewModel() {

    // Состояние для списка приложений - используем mutableStateOf
    private val _apps = mutableStateOf<List<AppModel>>(emptyList())
    val apps: State<List<AppModel>> = _apps

    // Состояние для загрузки
    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    // Состояние для Snackbar
    private val _showSnackbar = mutableStateOf(false)
    val showSnackbar: State<Boolean> = _showSnackbar

    // Текст для Snackbar
    private val _snackbarMessage = mutableStateOf("")
    val snackbarMessage: State<String> = _snackbarMessage

    init {
        loadApps()
    }

    // Загрузка приложений (с имитацией задержки, чтобы показать загрузку)
    fun loadApps() {
        viewModelScope.launch {
            _isLoading.value = true
            // Имитация загрузки из интернета
            delay(1000)
            _apps.value = MockData.appList
            _isLoading.value = false
        }
    }

    // Обработка клика по логотипу
    fun onLogoClick() {
        _snackbarMessage.value = "Добро пожаловать в RuStore!"
        _showSnackbar.value = true
    }

    // Сброс Snackbar (вызываем после показа)
    fun onSnackbarShown() {
        _showSnackbar.value = false
        _snackbarMessage.value = ""
    }

    // Получить приложение по ID (для детального экрана)
    fun getAppById(appId: Int): AppModel? {
        return _apps.value.find { it.id == appId }
    }
}