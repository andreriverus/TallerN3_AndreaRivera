package com.edu.uptc.phone.persistence

import com.edu.uptc.phone.constants.CommonConstants
import com.edu.uptc.phone.interfaces.IActionsFile
import com.edu.uptc.phone.model.Venta
import java.io.File

class VentaPersistence(private var ventas: MutableList<Venta>, private val pathFile: String) : IActionsFile {

    override fun loadFile() {
        val archivo = File(this.pathFile)

        if (!archivo.exists()) {
            this.ventas.clear()
            return
        }

        try {
            val lineas = archivo.readLines()
            this.ventas.clear()

            lineas.filter { it.isNotBlank() }
                .forEach { linea ->
                    val partes = linea.split(CommonConstants.SEPARATOR_FILE)
                    if (partes.size == 6) {
                        val venta = Venta(
                            id = partes[0].toInt(),
                            idCelular = partes[1].toInt(),
                            fechaVenta = partes[2].trim(),
                            precioVenta = partes[3].toDouble(),
                            vendedor = partes[4].trim(),
                            metodoPago = partes[5].trim()
                        )
                        this.ventas.add(venta)
                    }
                }
        } catch (e: Exception) {
            this.ventas.clear()
        }
    }

    override fun dumpFile(append: Boolean) {
        try {
            val archivo = File(this.pathFile)
            archivo.parentFile?.mkdirs()

            val contenido = this.ventas.joinToString("\n") { venta ->
                "${venta.id}${CommonConstants.SEPARATOR_FILE}" +
                        "${venta.idCelular}${CommonConstants.SEPARATOR_FILE}" +
                        "${venta.fechaVenta}${CommonConstants.SEPARATOR_FILE}" +
                        "${venta.precioVenta}${CommonConstants.SEPARATOR_FILE}" +
                        "${venta.vendedor}${CommonConstants.SEPARATOR_FILE}" +
                        "${venta.metodoPago}"
            }

            if (append) {
                archivo.appendText("$contenido\n")
            } else {
                archivo.writeText(contenido)
            }
        } catch (e: Exception) {
            println("Error al guardar ventas: ${e.message}")
        }
    }
}