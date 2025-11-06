package com.edu.uptc.phone.model

data class Venta(
    val id: Int,
    val idCelular: Int,
    val fechaVenta: String,
    val precioVenta: Double,
    val vendedor: String,
    val metodoPago: String
)