package com.edu.uptc.phone.controller

import com.edu.uptc.phone.model.Celular
import com.edu.uptc.phone.persistence.CelularPersistence
import com.edu.uptc.phone.util.BinarySearch
import com.edu.uptc.phone.constants.CommonConstants
import org.jfree.chart.ChartFactory
import org.jfree.chart.ChartPanel
import org.jfree.chart.JFreeChart
import org.jfree.chart.plot.PlotOrientation
import org.jfree.data.category.DefaultCategoryDataset
import org.jfree.data.general.DefaultPieDataset
import javax.swing.JFrame

class CelularController {
    private val celulares = mutableListOf<Celular>()
    private val persistence = CelularPersistence(celulares, CommonConstants.CELULARES_FILE)

    init {
        cargarCelulares()
    }

    private fun cargarCelulares() {
        persistence.loadFile()
    }

    fun agregarCelular(celular: Celular): Boolean {
        if (BinarySearch.buscarCelularPorId(celulares, celular.id) != null) {
            println("Error Ya existe un celular con ID ${celular.id}")
            return false
        }
        celulares.add(celular)
        persistence.dumpFile()
        return true
    }

    fun buscarCelularPorId(id: Int): Celular? {
        return BinarySearch.buscarCelularPorId(celulares, id)
    }

    fun actualizarCelular(id: Int, nuevoCelular: Celular): Boolean {
        val indice = BinarySearch.buscarIndiceCelular(celulares, id)
        if (indice != -1) {
            celulares[indice] = nuevoCelular
            persistence.dumpFile()
            return true
        }
        return false
    }

    fun eliminarCelular(id: Int): Boolean {
        val indice = BinarySearch.buscarIndiceCelular(celulares, id)
        if (indice != -1) {
            celulares.removeAt(indice)
            persistence.dumpFile()
            return true
        }
        return false
    }

    fun listarCelulares() {
        if (celulares.isEmpty()) {
            println("No hay celulares registrados")
            return
        }
        println("\n--- LISTA DE CELULARES ---")
        celulares.forEach { celular ->
            println("ID: ${celular.id} | ${celular.marca} ${celular.modelo} | $${celular.precio} | ${celular.almacenamiento}GB | ${celular.sistemaOperativo}")
        }
    }

    fun obtenerCelulares(): List<Celular> = celulares.toList()

    fun generarReporteBarrasPrecios() {
        if (celulares.isEmpty()) {
            println("No hay celulares para generar reporte")
            return
        }

        val dataset = DefaultCategoryDataset()
        celulares.forEach { celular ->
            dataset.addValue(celular.precio, "Precio", "${celular.marca} ${celular.modelo}")
        }

        val chart: JFreeChart = ChartFactory.createBarChart(
            "Precios de Celulares - Barras",
            "Modelos",
            "Precio",
            dataset,
            PlotOrientation.VERTICAL,
            true, true, false
        )

        mostrarGrafico(chart, "Reporte Precios Celulares - Barras")
    }

    fun generarReporteLineasPrecios() {
        if (celulares.isEmpty()) {
            println("No hay celulares para generar reporte")
            return
        }

        val dataset = DefaultCategoryDataset()
        celulares.sortedBy { it.id }.forEachIndexed { index, celular ->
            dataset.addValue(celular.precio, "Precio", "Celular ${index + 1}")
        }

        val chart: JFreeChart = ChartFactory.createLineChart(
            "Evolución de Precios - Líneas",
            "Celulares",
            "Precio",
            dataset,
            PlotOrientation.VERTICAL,
            true, true, false
        )

        mostrarGrafico(chart, "Reporte Precios Celulares - Líneas")
    }

    fun generarReporteTortaPrecios() {
        if (celulares.isEmpty()) {
            println("No hay celulares para generar reporte")
            return
        }

        val dataset = DefaultPieDataset<String>()
        val rangos = mapOf(
            "Económicos (<800000)" to celulares.count { it.precio < 800000 },
            "Medios (800000-1200000)" to celulares.count { it.precio in 800000.0..1200000.0 },
            "Altos (>1200000)" to celulares.count { it.precio > 1200000 }
        )

        rangos.forEach { (rango, cantidad) ->
            if (cantidad > 0) dataset.setValue(rango, cantidad)
        }

        val chart: JFreeChart = ChartFactory.createPieChart(
            "Distribución por Rango de Precio - Torta",
            dataset,
            true, true, false
        )

        mostrarGrafico(chart, "Reporte Precios Celulares - Torta")
    }

    private fun mostrarGrafico(chart: JFreeChart, titulo: String) {
        val frame = JFrame(titulo)
        frame.contentPane.add(ChartPanel(chart))
        frame.setSize(800, 600)
        frame.defaultCloseOperation = JFrame.DISPOSE_ON_CLOSE
        frame.isVisible = true
        frame.setLocationRelativeTo(null)
    }
}