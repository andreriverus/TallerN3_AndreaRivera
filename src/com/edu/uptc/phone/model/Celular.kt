package com.edu.uptc.phone.model

data class Celular(
    val id: Int,
    val marca: String,
    val modelo: String,
    val precio: Double,
    val almacenamiento: Int,
    val sistemaOperativo: String
)