package com.example.myapplicationvk

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextInput: EditText
    private lateinit var btnOpenSecond: Button
    private lateinit var btnCall: Button
    private lateinit var btnShare: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Это строка 21 в ошибке

        supportActionBar?.hide()

        setContentView(R.layout.activity_main)
        // Инициализация элементов
        editTextInput = findViewById(R.id.editTextInput)
        btnOpenSecond = findViewById(R.id.btnOpenSecond)
        btnCall = findViewById(R.id.btnCall)
        btnShare = findViewById(R.id.btnShare)

        // Обработчики кнопок
        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Явный Intent
        btnOpenSecond.setOnClickListener {
            val inputText = editTextInput.text.toString().trim()

            if (inputText.isEmpty()) {
                Toast.makeText(this, "Введите текст", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("key_text", inputText)
            startActivity(intent)
        }

        // Неявный Intent для звонка
        btnCall.setOnClickListener {
            val phoneNumber = editTextInput.text.toString().trim()

            when {
                phoneNumber.isEmpty() -> {
                    Toast.makeText(this, "Введите номер телефона", Toast.LENGTH_SHORT).show()
                }

                phoneNumber.replace("[^0-9]".toRegex(), "").length < 5 -> {
                    Toast.makeText(this, "Введите корректный номер телефона", Toast.LENGTH_SHORT)
                        .show()
                }

                else -> {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:$phoneNumber")
                    }

                    if (intent.resolveActivity(packageManager) != null) {
                        startActivity(intent)
                    } else {
                        Toast.makeText(this, "Нет приложения для звонков", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            }
        }

        // Системный Intent для отправки текста
        btnShare.setOnClickListener {
            val shareText = editTextInput.text.toString().trim()

            if (shareText.isEmpty()) {
                Toast.makeText(this, "Введите текст для публикации", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }

            startActivity(Intent.createChooser(intent, "Поделиться через..."))
        }
    }
}