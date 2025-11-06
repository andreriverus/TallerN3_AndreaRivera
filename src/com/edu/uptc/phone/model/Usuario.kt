package com.edu.uptc.phone.model

data class Usuario(
    val username: String,
    val password: String,
    val preguntaSeguridad: String,
    val respuestaSeguridad: String
)