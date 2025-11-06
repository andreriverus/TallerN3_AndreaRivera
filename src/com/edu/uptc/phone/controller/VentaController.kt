package com.edu.uptc.phone.controller

import com.edu.uptc.phone.model.Venta
import com.edu.uptc.phone.persistence.VentaPersistence
import com.edu.uptc.phone.util.BinarySearch
import com.edu.uptc.phone.constants.CommonConstants
import org.jfree.chart.ChartFactory
import org.jfree.chart.ChartPanel
import org.jfree.chart.JFreeChart
import org.jfree.chart.plot.PlotOrientation
import org.jfree.data.category.DefaultCategoryDataset
import org.jfree.data.general.DefaultPieDataset
import javax.swing.JFrame

class VentaController {
    private val ventas = mutableListOf<Venta>()
    private val persistence = VentaPersistence(ventas, CommonConstants.VENTAS_FILE)

    init {
        cargarVentas()
    }

    private fun cargarVentas() {
        persistence.loadFile()
    }

    fun agregarVenta(venta: Venta): Boolean {
        if (BinarySearch.buscarVentaPorId(ventas, venta.id) != null) {
            println("Error Ya existe una venta con ID ${venta.id}")
            return false
        }
        ventas.add(venta)
        persistence.dumpFile()
        return true
    }

    fun buscarVentaPorId(id: Int): Venta? {
        return BinarySearch.buscarVentaPorId(ventas, id)
    }

    fun actualizarVenta(id: Int, nuevaVenta: Venta): Boolean {
        val indice = BinarySearch.buscarIndiceVenta(ventas, id)
        if (indice != -1) {
            ventas[indice] = nuevaVenta
            persistence.dumpFile()
            return true
        }
        return false
    }

    fun eliminarVenta(id: Int): Boolean {
        val indice = BinarySearch.buscarIndiceVenta(ventas, id)
        if (indice != -1) {
            ventas.removeAt(indice)
            persistence.dumpFile()
            return true
        }
        return false
    }

    fun listarVentas() {
        if (ventas.isEmpty()) {
            println("No hay ventas registradas")
            return
        }
        println("\n--- LISTA DE VENTAS ---")
        ventas.forEach { venta ->
            println("ID: ${venta.id} | Celular ID: ${venta.idCelular} | $${venta.precioVenta} | ${venta.vendedor} | ${venta.fechaVenta} | ${venta.metodoPago}")
        }
    }

    fun obtenerVentas(): List<Venta> = ventas.toList()

    fun generarReporteBarrasPrecios() {
        if (ventas.isEmpty()) {
            println("No hay ventas para generar reporte")
            return
        }

        val dataset = DefaultCategoryDataset()
        ventas.forEach { venta ->
            dataset.addValue(venta.precioVenta, "Venta", "Venta ${venta.id}")
        }

        val chart: JFreeChart = ChartFactory.createBarChart(
            "Precios de Ventas - Barras",
            "Ventas",
            "Precio",
            dataset,
            PlotOrientation.VERTICAL,
            true, true, false
        )

        mostrarGrafico(chart, "Reporte Precios Ventas - Barras")
    }

    fun generarReporteLineasPrecios() {
        if (ventas.isEmpty()) {
            println("No hay ventas para generar reporte")
            return
        }

        val dataset = DefaultCategoryDataset()
        ventas.sortedBy { it.fechaVenta }.forEachIndexed { index, venta ->
            dataset.addValue(venta.precioVenta, "Precio", "Venta ${index + 1}")
        }

        val chart: JFreeChart = ChartFactory.createLineChart(
            "Evolución de Precios de Ventas - Líneas",
            "Ventas",
            "Precio",
            dataset,
            PlotOrientation.VERTICAL,
            true, true, false
        )

        mostrarGrafico(chart, "Reporte Precios Ventas - Líneas")
    }

    fun generarReporteTortaPrecios() {
        if (ventas.isEmpty()) {
            println("No hay ventas para generar reporte")
            return
        }

        val dataset = DefaultPieDataset<String>()
        val rangos = mapOf(
            "Pequeñas (<800000)" to ventas.count { it.precioVenta < 800000},
            "Medianas (800000-1200000)" to ventas.count { it.precioVenta in 800000.0..1200000.0 },
            "Grandes (>1200000)" to ventas.count { it.precioVenta > 1200000 }
        )

        rangos.forEach { (rango, cantidad) ->
            if (cantidad > 0) dataset.setValue(rango, cantidad)
        }

        val chart: JFreeChart = ChartFactory.createPieChart(
            "Distribución de Ventas por Rango - Torta",
            dataset,
            true, true, false
        )

        mostrarGrafico(chart, "Reporte Precios Ventas - Torta")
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