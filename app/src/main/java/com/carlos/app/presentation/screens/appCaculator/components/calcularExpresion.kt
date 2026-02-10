package com.carlos.app.presentation.screens.appCaculator.components

fun calcularExpresion(expresion: String): String {
    try {
        val resultado = evaluarExpresion(expresion)
        return if (resultado % 1 == 0.0) resultado.toInt().toString() else resultado.toString()
    } catch (e: Exception) {
        return "Error"
    }
}