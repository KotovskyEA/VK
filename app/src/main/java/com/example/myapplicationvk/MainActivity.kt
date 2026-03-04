package com.example.myapplicationvk

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val editText = findViewById<EditText>(R.id.editText)
        val buttonOpen = findViewById<Button>(R.id.buttonOpen)

        // Обработчик нажатия кнопки
        buttonOpen.setOnClickListener {
            val text = editText.text.toString()

            // Создаем явный Intent для перехода на SecondActivity
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("KEY_TEXT", text)
            startActivity(intent)
        }
    }
}
