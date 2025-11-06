package com.edu.uptc.phone.controller

import com.edu.uptc.phone.model.Usuario
import com.edu.uptc.phone.persistence.UserPersistence
import com.edu.uptc.phone.constants.CommonConstants

class UserController {
    private val usuarios = mutableListOf<Usuario>()
    private val persistence = UserPersistence(usuarios, CommonConstants.USUARIOS_FILE)

    init {
        cargarUsuarios()
    }

    private fun cargarUsuarios() {
        persistence.loadFile()
    }

    fun agregarUsuario(usuario: Usuario): Boolean {
        if (usuarios.any { it.username == usuario.username }) {
            println("Error El nombre de usuario ya existe")
            return false
        }

        usuarios.add(usuario)
        persistence.dumpFile()
        return true
    }

    fun validarUsuario(username: String, password: String): Boolean {
        return usuarios.any { it.username == username && it.password == password }
    }

    fun mostrarUsuarios() {
        if (usuarios.isEmpty()) {
            println("No hay usuarios registrados")
            return
        }
        println("\n--- LISTA DE USUARIOS ---")
        usuarios.forEach { usuario ->
            println("Usuario: ${usuario.username}")
        }
    }

    fun actualizarPassword(username: String, nuevaPassword: String, respuestaSeguridad: String): Boolean {
        val usuario = usuarios.find { it.username == username }
        if (usuario != null && usuario.respuestaSeguridad == respuestaSeguridad) {
            val index = usuarios.indexOf(usuario)
            usuarios[index] = usuario.copy(password = nuevaPassword)
            persistence.dumpFile()
            return true
        }
        return false
    }

    fun eliminarUsuario(username: String, password: String): Boolean {
        val usuario = usuarios.find { it.username == username && it.password == password }
        if (usuario != null) {
            usuarios.remove(usuario)
            persistence.dumpFile()
            return true
        }
        return false
    }

    fun obtenerPreguntaSeguridad(username: String): String? {
        return usuarios.find { it.username == username }?.preguntaSeguridad
    }
}