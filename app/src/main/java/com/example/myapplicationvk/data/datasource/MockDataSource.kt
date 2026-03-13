package com.example.myapplicationvk.data.datasource

import com.example.myapplicationvk.data.dto.AppDto

object MockDataSource {
    val appListDto = listOf(
        AppDto(
            id = 1,
            name = "Telegram",
            description = "Быстрый и безопасный мессенджер с множеством функций",
            iconRes = android.R.drawable.ic_dialog_email,
            rating = 4.8,
            downloads = "1 млрд+",
            size = "85 MB",
            category = "Социальные сети"
        ),
        AppDto(
            id = 2,
            name = "Spotify",
            description = "Миллионы треков и подкастов. Слушайте бесплатно",
            iconRes = android.R.drawable.ic_dialog_info,
            rating = 4.7,
            downloads = "500 млн+",
            size = "120 MB",
            category = "Музыка"
        ),
        AppDto(
            id = 3,
            name = "Google Maps",
            description = "Навигация, пробки и общественный транспорт",
            iconRes = android.R.drawable.ic_dialog_map,
            rating = 4.9,
            downloads = "10 млрд+",
            size = "95 MB",
            category = "Навигация"
        ),
        AppDto(
            id = 4,
            name = "YouTube",
            description = "Смотрите видео, каналы и новости",
            iconRes = android.R.drawable.ic_media_play,
            rating = 4.6,
            downloads = "5 млрд+",
            size = "110 MB",
            category = "Видео"
        ),
        AppDto(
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