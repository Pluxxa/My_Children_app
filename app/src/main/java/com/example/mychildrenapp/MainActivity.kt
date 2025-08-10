package com.example.mychildrenapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Кнопка для перехода к настройкам математики
        findViewById<Button>(R.id.btnMath).setOnClickListener {
            // Переход на MathSettingsActivity
            val intent = Intent(this, MathSettingsActivity::class.java)
            startActivity(intent)
        }

        // Кнопка для перехода к русскому алфавиту
        val alphabetButton = findViewById<Button>(R.id.btnRussian)
        alphabetButton.setOnClickListener {
            startActivity(Intent(this, AlphabetActivity::class.java))
        }

        // Кнопка для перехода к английскому алфавиту
        findViewById<Button>(R.id.btnEnglish).setOnClickListener {
            // Переход на EnglishAlphabetActivity
            val intent = Intent(this, EnglishAlphabetActivity::class.java)
            startActivity(intent)
        }
    }
}
