// AlphabetActivity.kt
package com.example.mychildrenapp

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AlphabetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alphabet)

        // Привязка кнопок и установка слушателей для каждой буквы
        val letters = listOf("letter1", "letter2", "letter3", "letter4", "letter5", "letter6", "letter7", "letter8", "letter9", "letter10", "letter11", "letter12", "letter13", "letter14", "letter15", "letter16", "letter17", "letter18", "letter19", "letter20", "letter21", "letter22", "letter23", "letter24", "letter25", "letter26", "letter27", "letter28", "letter29", "letter30", "letter31", "letter32", "letter33") // Добавьте все буквы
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
