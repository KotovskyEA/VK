package com.example.myapplicationvk.models

data class AppModel(
    val id: Int,
    val name: String,
    val description: String,
    val iconRes: Int,      // ID ресурса иконки
    val rating: Double,
    val downloads: String,
    val size: String,
    val category: String
)

// Хардкодим данные
object MockData {
    val appList = listOf(
        AppModel(
            id = 1,
            name = "Telegram",
            description = "Быстрый и безопасный мессенджер с множеством функций",
            iconRes = android.R.drawable.ic_dialog_email, // Временно используем системные иконки
            rating = 4.8,
            downloads = "1 млрд+",
            size = "85 MB",
            category = "Социальные сети"
        ),
        AppModel(
            id = 2,
            name = "Spotify",
            description = "Миллионы треков и подкастов. Слушайте бесплатно",
            iconRes = android.R.drawable.ic_dialog_info,
            rating = 4.7,
            downloads = "500 млн+",
            size = "120 MB",
            category = "Музыка"
        ),
        AppModel(
            id = 3,
            name = "Google Maps",
            description = "Навигация, пробки и общественный транспорт",
            iconRes = android.R.drawable.ic_dialog_map,
            rating = 4.9,
            downloads = "10 млрд+",
            size = "95 MB",
            category = "Навигация"
        ),
        AppModel(
            id = 4,
            name = "YouTube",
            description = "Смотрите видео, каналы и новости",
            iconRes = android.R.drawable.ic_media_play,
            rating = 4.6,
            downloads = "5 млрд+",
            size = "110 MB",
            category = "Видео"
        ),
        AppModel(
            id = 5,
            name = "Instagram",
            description = "Фото и видео с друзьями",
            iconRes = android.R.drawable.ic_dialog_email,
            rating = 4.5,
            downloads = "1 млрд+",
            size = "75 MB",
            category = "Социальные сети"
        )
    )
}