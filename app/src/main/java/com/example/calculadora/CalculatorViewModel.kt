package com.example.calculadora

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.*

data class CalculatorState(
    val displayValue: String = "0",
    val operation: String? = null,
    val previousValue: Double? = null,
    val waitingForOperand: Boolean = false,
    val history: List<String> = emptyList(),
    val isScientificMode: Boolean = false,
    val isDegreeMode: Boolean = true // true = degrees, false = radians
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
            val historyEntry = "${formatResult(currentState.previousValue)} ${currentState.operation} ${formatResult(currentValue)} = ${formatResult(result)}"
            
            _state.value = currentState.copy(
                displayValue = formatResult(result),
                operation = null,
                previousValue = null,
                waitingForOperand = true,
                history = (currentState.history + historyEntry).takeLast(10)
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
            "^" -> first.pow(second)
            else -> second
        }
    }

    private fun formatResult(value: Double): String {
        if (value.isNaN()) return "Error"
        if (value.isInfinite()) return "Error"
        
        return if (value % 1.0 == 0.0) {
            value.toLong().toString()
        } else {
            String.format("%.8f", value).trimEnd('0').trimEnd('.')
        }
    }
    
    fun toggleScientificMode() {
        _state.value = _state.value.copy(isScientificMode = !_state.value.isScientificMode)
    }
    
    fun toggleAngleMode() {
        _state.value = _state.value.copy(isDegreeMode = !_state.value.isDegreeMode)
    }
    
    fun clearHistory() {
        _state.value = _state.value.copy(history = emptyList())
    }
    
    fun onScientificOperation(operation: String) {
        val currentState = _state.value
        val value = currentState.displayValue.toDoubleOrNull() ?: return
        
        val result = when (operation) {
            "√" -> sqrt(value)
            "x²" -> value.pow(2)
            "x³" -> value.pow(3)
            "sin" -> if (currentState.isDegreeMode) sin(Math.toRadians(value)) else sin(value)
            "cos" -> if (currentState.isDegreeMode) cos(Math.toRadians(value)) else cos(value)
            "tan" -> if (currentState.isDegreeMode) tan(Math.toRadians(value)) else tan(value)
            "ln" -> ln(value)
            "log" -> log10(value)
            "e^x" -> exp(value)
            "1/x" -> 1 / value
            "π" -> PI
            "e" -> E
            else -> value
        }
        
        val historyEntry = "$operation($value) = ${formatResult(result)}"
        
        _state.value = currentState.copy(
            displayValue = formatResult(result),
            waitingForOperand = true,
            history = (currentState.history + historyEntry).takeLast(10)
        )
    }
    
    fun onPowerOperation() {
        val currentState = _state.value
        val currentValue = currentState.displayValue.toDoubleOrNull() ?: return
        
        _state.value = currentState.copy(
            operation = "^",
            previousValue = currentValue,
            waitingForOperand = true
        )
    }
}
