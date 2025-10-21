package com.calc.simplecalc.model

data class Calculation(
    val expression: String,
    val result: String,
    val timestamp: Long = System.currentTimeMillis()
)