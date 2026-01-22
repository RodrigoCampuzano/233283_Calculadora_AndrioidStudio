package com.example.calculadora.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.calculadora.domain.CalculatorUseCase

class CalculatorViewModel : ViewModel() {
    var display by mutableStateOf("0")
    private var firstNum = 0.0
    private var operator = ""
    private val useCase = CalculatorUseCase()

    fun onNumberClick(number: String) {
        display = if (display == "0") number else display + number
    }

    fun onOperatorClick(op: String) {
        firstNum = display.toDoubleOrNull() ?: 0.0
        operator = op
        display = "0"
    }

    fun onCalculate() {
        val secondNum = display.toDoubleOrNull() ?: 0.0
        display = useCase.execute(firstNum, secondNum, operator).toString()
    }

    fun onClear() {
        display = "0"
        firstNum = 0.0
        operator = ""
    }
}