package com.example.calculadora.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadora.presentation.viewmodel.CalculatorViewModel

@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = viewModel.display, fontSize = 48.sp, modifier = Modifier.fillMaxWidth().weight(1f))

        val buttons = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("C", "0", "=", "+")
        )

        buttons.forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                row.forEach { char ->
                    Button(onClick = {
                        when (char) {
                            "C" -> viewModel.onClear()
                            "=" -> viewModel.onCalculate()
                            "+", "-", "*", "/" -> viewModel.onOperatorClick(char)
                            else -> viewModel.onNumberClick(char)
                        }
                    }, modifier = Modifier.size(80.dp).padding(4.dp)) {
                        Text(char, fontSize = 24.sp)
                    }
                }
            }
        }
    }
}