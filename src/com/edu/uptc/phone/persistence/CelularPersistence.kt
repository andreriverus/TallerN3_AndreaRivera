package com.edu.uptc.phone.persistence

import com.edu.uptc.phone.constants.CommonConstants
import com.edu.uptc.phone.interfaces.IActionsFile
import com.edu.uptc.phone.model.Celular
import java.io.File

class CelularPersistence(private var celulares: MutableList<Celular>, private val pathFile: String) : IActionsFile {

    override fun loadFile() {
        val archivo = File(this.pathFile)

        if (!archivo.exists()) {
            this.celulares.clear()
            return
        }

        try {
            val lineas = archivo.readLines()
            this.celulares.clear()

            lineas.filter { it.isNotBlank() }
                .forEach { linea ->
                    val partes = linea.split(CommonConstants.SEPARATOR_FILE)
                    if (partes.size == 6) {
                        val celular = Celular(
                            id = partes[0].toInt(),
                            marca = partes[1].trim(),
                            modelo = partes[2].trim(),
                            precio = partes[3].toDouble(),
                            almacenamiento = partes[4].toInt(),
                            sistemaOperativo = partes[5].trim()
                        )
                        this.celulares.add(celular)
                    }
                }
        } catch (e: Exception) {
            this.celulares.clear()
        }
    }

    override fun dumpFile(append: Boolean) {
        try {
            val archivo = File(this.pathFile)
            archivo.parentFile?.mkdirs()

            val contenido = this.celulares.joinToString("\n") { celular ->
                "${celular.id}${CommonConstants.SEPARATOR_FILE}" +
                        "${celular.marca}${CommonConstants.SEPARATOR_FILE}" +
                        "${celular.modelo}${CommonConstants.SEPARATOR_FILE}" +
                        "${celular.precio}${CommonConstants.SEPARATOR_FILE}" +
                        "${celular.almacenamiento}${CommonConstants.SEPARATOR_FILE}" +
                        "${celular.sistemaOperativo}"
            }

            if (append) {
                archivo.appendText("$contenido\n")
            } else {
                archivo.writeText(contenido)
            }
        } catch (e: Exception) {
            println("Error al guardar celulares: ${e.message}")
        }
    }
}