package com.calc.simplecalc.repository

import com.calc.simplecalc.model.Calculation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CalculationRepository @Inject constructor() {
    private val _calculations = mutableListOf<Calculation>()
    private val _calculationsFlow = MutableStateFlow(_calculations.toList())

    val calculationsFlow: StateFlow<List<Calculation>> = _calculationsFlow

    fun addCalculation(calculation: Calculation) {
        _calculations.add(0, calculation)
        _calculationsFlow.value = _calculations.toList()
    }

    fun clearHistory() {
        _calculations.clear()
        _calculationsFlow.value = _calculations.toList()
    }
}