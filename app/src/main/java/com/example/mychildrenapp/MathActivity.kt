package com.example.mychildrenapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MathActivity : AppCompatActivity() {

    private lateinit var tvMathInfo: TextView
    private lateinit var selectedRanges: MutableList<String>
    private lateinit var selectedOperations: MutableList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_math)

        tvMathInfo = findViewById(R.id.tvMathInfo)
        selectedRanges = mutableListOf()
        selectedOperations = mutableListOf()

        setupButtons()
    }

    private fun setupButtons() {
        // Настройка диапазонов
        setupRangeButton(findViewById(R.id.btnRange1To10), "1-10")
        setupRangeButton(findViewById(R.id.btnRange1To50), "1-50")
        setupRangeButton(findViewById(R.id.btnRange1To100), "1-100")
        setupRangeButton(findViewById(R.id.btnRange1To500), "1-500")

        // Настройка операций
        setupOperationButton(findViewById(R.id.btnAddition), "Сложение")
        setupOperationButton(findViewById(R.id.btnSubtraction), "Вычитание")
        setupOperationButton(findViewById(R.id.btnMultiplication), "Умножение")
        setupOperationButton(findViewById(R.id.btnDivision), "Деление")
    }

    private fun setupRangeButton(button: Button, range: String) {
        button.setOnClickListener {
            if (selectedRanges.contains(range)) {
                selectedRanges.remove(range)
                button.setBackgroundColor(resources.getColor(android.R.color.transparent))
            } else {
                selectedRanges.add(range)
                button.setBackgroundColor(resources.getColor(android.R.color.holo_blue_light))
            }
            updateMathInfo()
        }
    }

    private fun setupOperationButton(button: Button, operation: String) {
        button.setOnClickListener {
            if (selectedOperations.contains(operation)) {
                selectedOperations.remove(operation)
                button.setBackgroundColor(resources.getColor(android.R.color.transparent))
            } else {
                selectedOperations.add(operation)
                button.setBackgroundColor(resources.getColor(android.R.color.holo_blue_light))
            }
            updateMathInfo()
        }
    }

    private fun updateMathInfo() {
        val ranges = selectedRanges.joinToString(", ")
        val operations = selectedOperations.joinToString(", ")
        tvMathInfo.text = "Выбранные диапазоны: $ranges\nВыбранные операции: $operations"
    }
}
