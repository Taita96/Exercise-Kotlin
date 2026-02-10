package com.carlos.app.presentation.screens.appCaculator.components

fun aplicarOperador(actual: Double, operador: Char, valor: Double): Double {
    return when (operador) {
        '+' -> actual + valor
        '−', '-' -> actual - valor
        '×', '*' -> actual * valor
        '÷', '/' -> actual / valor
        else -> valor
    }
}