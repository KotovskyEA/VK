package com.example.myapplicationvk

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var textViewReceived: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        supportActionBar?.hide()
        setContentView(R.layout.activity_second)

        // Инициализация элементов
        textViewReceived = findViewById(R.id.textViewReceived)
        btnBack = findViewById(R.id.btnBack)

        // Получаем переданные данные
        val receivedText = intent.getStringExtra("key_text")
        textViewReceived.text = receivedText ?: "Текст не получен"

        // Обработчик для кнопки "Назад"
        btnBack.setOnClickListener {
            finish()
        }
    }
}