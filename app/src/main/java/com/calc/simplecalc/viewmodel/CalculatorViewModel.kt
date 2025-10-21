package com.calc.simplecalc.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calc.simplecalc.model.Calculation
import com.calc.simplecalc.repository.CalculationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val repository: CalculationRepository
) : ViewModel() {

    private val _currentExpression = MutableStateFlow("")
    val currentExpression: StateFlow<String> = _currentExpression

    private val _calculationResult = MutableStateFlow("")
    val calculationResult: StateFlow<String> = _calculationResult

    val historyCalculations: StateFlow<List<Calculation>> = repository.calculationsFlow

    fun updateExpression(expression: String) {
        _currentExpression.value = expression
    }

    fun calculate() {
        val expression = _currentExpression.value.trim()
        if (expression.isEmpty()) {
            _calculationResult.value = "Введите выражение"
            return
        }

        viewModelScope.launch {
            try {
                val result = evaluateExpression(expression)
                val calculation = Calculation(expression, result.toString())
                repository.addCalculation(calculation)
                _calculationResult.value = "Результат: $result"
            } catch (e: Exception) {
                _calculationResult.value = "Ошибка: ${e.message}"
            }
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }

    private fun evaluateExpression(expression: String): Double {
        // Упрощенная реализация для демонстрации
        return try {
            val cleaned = expression.replace(" ", "")
            when {
                cleaned.contains("+") -> {
                    val parts = cleaned.split("+")
                    parts[0].toDouble() + parts[1].toDouble()
                }
                cleaned.contains("-") -> {
                    val parts = cleaned.split("-")
                    parts[0].toDouble() - parts[1].toDouble()
                }
                cleaned.contains("*") -> {
                    val parts = cleaned.split("*")
                    parts[0].toDouble() * parts[1].toDouble()
                }
                cleaned.contains("/") -> {
                    val parts = cleaned.split("/")
                    parts[0].toDouble() / parts[1].toDouble()
                }
                else -> cleaned.toDouble()
            }
        } catch (e: Exception) {
            throw IllegalArgumentException("Некорректное выражение: $expression")
        }
    }
}