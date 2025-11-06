package com.edu.uptc.phone.reports

import com.edu.uptc.phone.model.Celular
import com.edu.uptc.phone.model.Venta
import org.jfree.chart.ChartFactory
import org.jfree.chart.ChartPanel
import org.jfree.chart.JFreeChart
import org.jfree.chart.plot.PlotOrientation
import org.jfree.data.category.DefaultCategoryDataset
import org.jfree.data.general.DefaultPieDataset
import javax.swing.JFrame

class ReportGenerator {

    fun generarReportesCelulares(celulares: List<Celular>) {
        if (celulares.isEmpty()) {
            println("No hay datos de celulares para generar reportes")
            return
        }

        // Gráfico de Barras - Precios de celulares
        val datasetBarras = DefaultCategoryDataset()
        celulares.forEach { celular ->
            datasetBarras.addValue(celular.precio, "Precio", "${celular.marca} ${celular.modelo}")
        }

        val chartBarras: JFreeChart = ChartFactory.createBarChart(
            "Precios de Celulares",
            "Modelos",
            "Precio",
            datasetBarras,
            PlotOrientation.VERTICAL,
            true, true, false
        )

        // Gráfico de Líneas - Precios de celulares
        val datasetLineas = DefaultCategoryDataset()
        celulares.sortedBy { it.id }.forEach { celular ->
            datasetLineas.addValue(celular.precio, "Precio", "ID ${celular.id}")
        }

        val chartLineas: JFreeChart = ChartFactory.createLineChart(
            "Evolución de Precios de Celulares",
            "Celulares (por ID)",
            "Precio",
            datasetLineas,
            PlotOrientation.VERTICAL,
            true, true, false
        )

        // Gráfico de Torta - Distribución de precios por rangos
        val datasetTorta = DefaultPieDataset<String>() // ESPECIFICAR TIPO STRING
        val rangos = mapOf(
            "Económicos (<800000)" to celulares.count { it.precio < 800000 },
            "Medios (800000-500)" to celulares.count { it.precio in 800000.0..1200000.0 },
            "Altos (>1200000)" to celulares.count { it.precio > 1200000 }
        )

        rangos.forEach { (rango, cantidad) ->
            if (cantidad > 0) datasetTorta.setValue(rango, cantidad)
        }

        val chartTorta: JFreeChart = ChartFactory.createPieChart(
            "Distribución de Celulares por Rango de Precio",
            datasetTorta,
            true, true, false
        )

        mostrarGrafico(chartBarras, "Precios de Celulares - Barras")
        mostrarGrafico(chartLineas, "Precios de Celulares - Líneas")
        mostrarGrafico(chartTorta, "Precios de Celulares - Torta")
    }

    fun generarReportesVentas(ventas: List<Venta>) {
        if (ventas.isEmpty()) {
            println("No hay datos de ventas para generar reportes")
            return
        }

        // Gráfico de Barras - Precios de venta
        val datasetBarras = DefaultCategoryDataset()
        ventas.forEach { venta ->
            datasetBarras.addValue(venta.precioVenta, "Venta", "Venta ${venta.id}")
        }

        val chartBarras: JFreeChart = ChartFactory.createBarChart(
            "Precios de Ventas",
            "Ventas",
            "Precio",
            datasetBarras,
            PlotOrientation.VERTICAL,
            true, true, false
        )

        // Gráfico de Líneas - Precios de venta por fecha
        val datasetLineas = DefaultCategoryDataset()
        ventas.sortedBy { it.fechaVenta }.forEach { venta ->
            datasetLineas.addValue(venta.precioVenta, "Precio", venta.fechaVenta)
        }

        val chartLineas: JFreeChart = ChartFactory.createLineChart(
            "Evolución de Precios de Ventas",
            "Fecha",
            "Precio",
            datasetLineas,
            PlotOrientation.VERTICAL,
            true, true, false
        )

        val datasetTorta = DefaultPieDataset<String>() // ESPECIFICAR TIPO STRING
        val rangos = mapOf(
            "Pequeñas (<800000)" to ventas.count { it.precioVenta < 800000 },
            "Medianas (800000-1200000)" to ventas.count { it.precioVenta in 800000.0..1200000.0 },
            "Grandes (>1200000)" to ventas.count { it.precioVenta > 1200000 }
        )

        rangos.forEach { (rango, cantidad) ->
            if (cantidad > 0) datasetTorta.setValue(rango, cantidad)
        }

        val chartTorta: JFreeChart = ChartFactory.createPieChart(
            "Distribución de Ventas por Rango de Precio",
            datasetTorta,
            true, true, false
        )

        mostrarGrafico(chartBarras, "Precios de Ventas - Barras")
        mostrarGrafico(chartLineas, "Precios de Ventas - Líneas")
        mostrarGrafico(chartTorta, "Precios de Ventas - Torta")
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