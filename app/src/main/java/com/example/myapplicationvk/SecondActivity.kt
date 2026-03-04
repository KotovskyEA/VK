package com.example.myapplicationvk

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Находим TextView по ID
        val textView = findViewById<TextView>(R.id.textView)

        // Получаем переданные данные
        val receivedText = intent.getStringExtra("KEY_TEXT")

        // Отображаем текст
        textView.text = receivedText ?: "Текст не получен"
    }
}