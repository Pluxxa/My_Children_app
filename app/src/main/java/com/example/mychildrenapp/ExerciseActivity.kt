package com.example.mychildrenapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random
import android.widget.EditText

class ExerciseActivity : AppCompatActivity() {

    private lateinit var exampleTextView: TextView
    private lateinit var checkButton: Button
    private lateinit var backButton: Button
    private var correctAnswer: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise)

        exampleTextView = findViewById(R.id.exampleText)
        checkButton = findViewById(R.id.checkAnswerButton)
        backButton = findViewById(R.id.backButton)

        // Получение диапазонов и операций из Intent
        val rangeStarts = intent.getIntegerArrayListExtra("rangeStarts") ?: arrayListOf()
        val rangeEnds = intent.getIntegerArrayListExtra("rangeEnds") ?: arrayListOf()
        val selectedOperations = intent.getStringArrayListExtra("operations") ?: arrayListOf()

        val selectedRanges = rangeStarts.zip(rangeEnds).map { it.first..it.second }

        // Генерируем первый пример
            generateNewExample(selectedRanges, selectedOperations)

        checkButton.setOnClickListener {
            val answerEditText = findViewById<EditText>(R.id.answerEditText) // Убедитесь, что это правильный ID
            val userAnswerText = answerEditText.text.toString()
            val userAnswer = userAnswerText.toIntOrNull()

            if (userAnswer != null && userAnswer == correctAnswer) {
                Toast.makeText(this, "Ответ правильный!", Toast.LENGTH_SHORT).show()
                generateNewExample(selectedRanges, selectedOperations)
                answerEditText.text.clear() // Очистка поля ввода
            } else {
                Toast.makeText(this, "Ответ неправильный, попробуйте еще раз.", Toast.LENGTH_SHORT).show()
            }
        }

        backButton.setOnClickListener {
            finish()
        }
    }


    private fun generateNewExample(selectedRanges: List<IntRange>, selectedOperations: List<String>) {
        val range = selectedRanges.random()  // Выбор случайного диапазона из выбранных пользователем
        val operation = selectedOperations.random()
        var num1 = range.random()
        var num2 = range.random()

        // Инициализация переменных для примера и ответа
        var example = ""
        var answer = 0

        when (operation) {
            "+" -> {
                example = "$num1 + $num2"
                answer = num1 + num2
            }
            "-" -> {
                if (num1 < num2) {  // Убедимся, что результат не будет отрицательным
                    val temp = num1
                    num1 = num2
                    num2 = temp
                }
                example = "$num1 - $num2"
                answer = num1 - num2
            }
            "*" -> {
                example = "$num1 * $num2"
                answer = num1 * num2
            }
            "/" -> {
                // Проверка деления на ноль и целочисленного результата
                while (num2 == 0 || num1 % num2 != 0) {
                    num1 = range.random()
                    num2 = range.random()
                }
                example = "$num1 / $num2"
                answer = num1 / num2
            }
        }

        // Установка текста примера и сохранение ответа
        exampleTextView.text = example
        correctAnswer = answer
    }


}
