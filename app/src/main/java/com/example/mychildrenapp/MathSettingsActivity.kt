package com.example.mychildrenapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MathSettingsActivity : AppCompatActivity() {

    private lateinit var rangeButtons: List<Button>
    private lateinit var operationButtons: List<Button>
    private lateinit var startExerciseButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_math_settings)

        rangeButtons = listOf(
            findViewById(R.id.range1Button),
            findViewById(R.id.range2Button),
            findViewById(R.id.range3Button),
            findViewById(R.id.range4Button)
        )

        operationButtons = listOf(
            findViewById(R.id.additionButton),
            findViewById(R.id.subtractionButton),
            findViewById(R.id.multiplicationButton),
            findViewById(R.id.divisionButton)
        )

        startExerciseButton = findViewById(R.id.startExercise)

        // Установка слушателей для диапазонов
        for (button in rangeButtons) {
            button.setOnClickListener {
                toggleButtonSelection(button)
            }
        }

        // Установка слушателей для операций
        for (button in operationButtons) {
            button.setOnClickListener {
                toggleButtonSelection(button)
            }
        }

        startExerciseButton.setOnClickListener {
            val selectedRanges = rangeButtons.filter { it.currentTextColor == Color.GREEN }
                .map {
                    when (it.id) {
                        R.id.range1Button -> 1..10
                        R.id.range2Button -> 10..20
                        R.id.range3Button -> 20..30
                        R.id.range4Button -> 30..40
                        else -> 1..10
                    }
                }

            val selectedOperations = operationButtons.filter { it.currentTextColor == Color.GREEN }
                .map { it.text.toString() }

            if (selectedRanges.isEmpty() || selectedOperations.isEmpty()) {
                Toast.makeText(this, "Пожалуйста, выберите диапазоны и операции", Toast.LENGTH_SHORT).show()
            } else {
                // Создаем Intent с передачей данных
                val intent = Intent(this, ExerciseActivity::class.java).apply {
                    putIntegerArrayListExtra("rangeStarts", ArrayList(selectedRanges.map { it.start }))
                    putIntegerArrayListExtra("rangeEnds", ArrayList(selectedRanges.map { it.endInclusive }))
                    putStringArrayListExtra("operations", ArrayList(selectedOperations))
                }
                startActivity(intent)
            }
        }

    }

    private fun toggleButtonSelection(button: Button) {
        if (button.currentTextColor == Color.GREEN) {
            button.setTextColor(Color.BLACK) // Снимаем выделение
        } else {
            button.setTextColor(Color.GREEN) // Устанавливаем выделение
        }
    }
}
