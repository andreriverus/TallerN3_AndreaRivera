package com.edu.uptc.phone.persistence

import com.edu.uptc.phone.constants.CommonConstants
import com.edu.uptc.phone.interfaces.IActionsFile
import com.edu.uptc.phone.model.Usuario
import java.io.File

class UserPersistence(private var usuarios: MutableList<Usuario>, private val pathFile: String) : IActionsFile {

    override fun loadFile() {
        val archivo = File(this.pathFile)

        if (!archivo.exists()) {
            this.usuarios.clear()
            return
        }

        try {
            val lineas = archivo.readLines()
            this.usuarios.clear()

            lineas.filter { it.isNotBlank() }
                .forEach { linea ->
                    val partes = linea.split(CommonConstants.SEPARATOR_FILE)
                    if (partes.size == 4) {
                        val usuario = Usuario(
                            username = partes[0].trim(),
                            password = partes[1].trim(),
                            preguntaSeguridad = partes[2].trim(),
                            respuestaSeguridad = partes[3].trim()
                        )
                        this.usuarios.add(usuario)
                    }
                }
        } catch (e: Exception) {
            this.usuarios.clear()
        }
    }

    override fun dumpFile(append: Boolean) {
        try {
            val archivo = File(this.pathFile)
            archivo.parentFile?.mkdirs()

            val contenido = this.usuarios.joinToString("\n") { usuario ->
                "${usuario.username}${CommonConstants.SEPARATOR_FILE}" +
                        "${usuario.password}${CommonConstants.SEPARATOR_FILE}" +
                        "${usuario.preguntaSeguridad}${CommonConstants.SEPARATOR_FILE}" +
                        "${usuario.respuestaSeguridad}"
            }

            if (append) {
                archivo.appendText("$contenido\n")
            } else {
                archivo.writeText(contenido)
            }
        } catch (e: Exception) {
            println("Error al guardar usuarios: ${e.message}")
        }
    }
}