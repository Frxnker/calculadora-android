package com.example.calculadora

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CalculatorState(
    val displayValue: String = "0",
    val operation: String? = null,
    val previousValue: Double? = null,
    val waitingForOperand: Boolean = false
)

class CalculatorViewModel : ViewModel() {
    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()

    fun onNumberClick(number: String) {
        val currentState = _state.value
        
        if (currentState.waitingForOperand) {
            _state.value = currentState.copy(
                displayValue = number,
                waitingForOperand = false
            )
        } else {
            val newDisplay = if (currentState.displayValue == "0") {
                number
            } else {
                currentState.displayValue + number
            }
            _state.value = currentState.copy(displayValue = newDisplay)
        }
    }

    fun onDecimalClick() {
        val currentState = _state.value
        
        if (currentState.waitingForOperand) {
            _state.value = currentState.copy(
                displayValue = "0.",
                waitingForOperand = false
            )
        } else if (!currentState.displayValue.contains(".")) {
            _state.value = currentState.copy(
                displayValue = currentState.displayValue + "."
            )
        }
    }

    fun onOperationClick(operation: String) {
        val currentState = _state.value
        val currentValue = currentState.displayValue.toDoubleOrNull() ?: return

        if (currentState.previousValue != null && currentState.operation != null && !currentState.waitingForOperand) {
            val result = performOperation(
                currentState.previousValue,
                currentValue,
                currentState.operation
            )
            _state.value = CalculatorState(
                displayValue = formatResult(result),
                operation = operation,
                previousValue = result,
                waitingForOperand = true
            )
        } else {
            _state.value = currentState.copy(
                operation = operation,
                previousValue = currentValue,
                waitingForOperand = true
            )
        }
    }

    fun onEqualsClick() {
        val currentState = _state.value
        val currentValue = currentState.displayValue.toDoubleOrNull() ?: return
        
        if (currentState.previousValue != null && currentState.operation != null) {
            val result = performOperation(
                currentState.previousValue,
                currentValue,
                currentState.operation
            )
            _state.value = CalculatorState(
                displayValue = formatResult(result),
                operation = null,
                previousValue = null,
                waitingForOperand = true
            )
        }
    }

    fun onClearClick() {
        _state.value = CalculatorState()
    }

    fun onBackspaceClick() {
        val currentState = _state.value
        
        if (currentState.waitingForOperand) {
            return
        }
        
        val newDisplay = if (currentState.displayValue.length > 1) {
            currentState.displayValue.dropLast(1)
        } else {
            "0"
        }
        _state.value = currentState.copy(displayValue = newDisplay)
    }

    fun onPlusMinusClick() {
        val currentState = _state.value
        val value = currentState.displayValue.toDoubleOrNull() ?: return
        
        _state.value = currentState.copy(
            displayValue = formatResult(-value)
        )
    }

    fun onPercentClick() {
        val currentState = _state.value
        val value = currentState.displayValue.toDoubleOrNull() ?: return
        
        _state.value = currentState.copy(
            displayValue = formatResult(value / 100)
        )
    }

    private fun performOperation(first: Double, second: Double, operation: String): Double {
        return when (operation) {
            "+" -> first + second
            "-" -> first - second
            "×" -> first * second
            "÷" -> if (second != 0.0) first / second else Double.NaN
            else -> second
        }
    }

    private fun formatResult(value: Double): String {
        if (value.isNaN()) return "Error"
        if (value.isInfinite()) return "Error"
        
        return if (value % 1.0 == 0.0) {
            value.toLong().toString()
        } else {
            value.toString()
        }
    }
}
