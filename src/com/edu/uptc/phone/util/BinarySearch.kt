package com.edu.uptc.phone.util

import com.edu.uptc.phone.model.Celular
import com.edu.uptc.phone.model.Venta

object BinarySearch {

    fun buscarCelularPorId(celulares: List<Celular>, id: Int): Celular? {
        val listaOrdenada = celulares.sortedBy { it.id }
        var izquierda = 0
        var derecha = listaOrdenada.size - 1

        while (izquierda <= derecha) {
            val medio = (izquierda + derecha) / 2
            val celularMedio = listaOrdenada[medio]

            when {
                celularMedio.id == id -> return celularMedio
                celularMedio.id < id -> izquierda = medio + 1
                else -> derecha = medio - 1
            }
        }
        return null
    }

    fun buscarIndiceCelular(celulares: MutableList<Celular>, id: Int): Int {
        val listaOrdenada = celulares.sortedBy { it.id }
        var izquierda = 0
        var derecha = listaOrdenada.size - 1

        while (izquierda <= derecha) {
            val medio = (izquierda + derecha) / 2
            val celularMedio = listaOrdenada[medio]

            when {
                celularMedio.id == id -> return celulares.indexOf(celularMedio)
                celularMedio.id < id -> izquierda = medio + 1
                else -> derecha = medio - 1
            }
        }
        return -1
    }

    fun buscarVentaPorId(ventas: List<Venta>, id: Int): Venta? {
        val listaOrdenada = ventas.sortedBy { it.id }
        var izquierda = 0
        var derecha = listaOrdenada.size - 1

        while (izquierda <= derecha) {
            val medio = (izquierda + derecha) / 2
            val ventaMedio = listaOrdenada[medio]

            when {
                ventaMedio.id == id -> return ventaMedio
                ventaMedio.id < id -> izquierda = medio + 1
                else -> derecha = medio - 1
            }
        }
        return null
    }

    fun buscarIndiceVenta(ventas: MutableList<Venta>, id: Int): Int {
        val listaOrdenada = ventas.sortedBy { it.id }
        var izquierda = 0
        var derecha = listaOrdenada.size - 1

        while (izquierda <= derecha) {
            val medio = (izquierda + derecha) / 2
            val ventaMedio = listaOrdenada[medio]

            when {
                ventaMedio.id == id -> return ventas.indexOf(ventaMedio)
                ventaMedio.id < id -> izquierda = medio + 1
                else -> derecha = medio - 1
            }
        }
        return -1
    }
}