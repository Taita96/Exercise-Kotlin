package com.carlos.app.presentation.screens.appCaculator.components

fun evaluarExpresion(expresion: String): Double {
    var resultado = 0.0
    var operadorActual = '+'
    var i = 0

    while (i < expresion.length) {
        var c = expresion[i]

        // Leer número completo (incluyendo punto decimal)
        if (c.isDigit() || c == '.') {
            val start = i
            while (i < expresion.length && (expresion[i].isDigit() || expresion[i] == '.')) i++
            val numero = expresion.substring(start, i).toDouble()
            resultado = aplicarOperador(resultado, operadorActual, numero)
            continue
        }

        // Manejo de operador
        if ("+-*/".contains(c)) {
            operadorActual = c
        }

        i++
    }

    return resultado
}