package com.example.mychildrenapp

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class EnglishAlphabetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_english_alphabet)

        // Привязка кнопок и установка слушателей для каждой буквы
        val letters = listOf("letter_a", "letter_b", "letter_c", "letter_d", "letter_e", "letter_f", "letter_g", "letter_h", "letter_i", "letter_j", "letter_k", "letter_l", "letter_m", "letter_n", "letter_o", "letter_p", "letter_q", "letter_r", "letter_s", "letter_t", "letter_u", "letter_v", "letter_w", "letter_x", "letter_y", "letter_z") // Добавьте все буквы
        letters.forEach { letter ->
            val buttonId = resources.getIdentifier("button$letter", "id", packageName)
            val button = findViewById<Button>(buttonId)
            button?.setOnClickListener {
                playLetterSound(letter)
            }
        }
    }

    private fun playLetterSound(letter: String) {
        // Подгрузка звука для каждой буквы
        val soundId = resources.getIdentifier(letter, "raw", packageName)
        if (soundId != 0) {
            val mediaPlayer = MediaPlayer.create(this, soundId)
            mediaPlayer.start()
            mediaPlayer.setOnCompletionListener {
                it.release()
            }
        }
    }
}