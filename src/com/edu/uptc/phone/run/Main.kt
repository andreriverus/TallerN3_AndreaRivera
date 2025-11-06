package com.edu.uptc.phone.run

import com.edu.uptc.phone.controller.CelularController
import com.edu.uptc.phone.controller.UserController
import com.edu.uptc.phone.controller.VentaController
import com.edu.uptc.phone.model.Celular
import com.edu.uptc.phone.model.Usuario
import com.edu.uptc.phone.model.Venta
import java.util.*

fun main() {
    val userController = UserController()
    val celularController = CelularController()
    val ventaController = VentaController()
    val scanner = Scanner(System.`in`)

    while (true) {
        println("\n--- SISTEMA DE GESTIÓN DE CELULARES ---")
        println("1 - Login")
        println("2 - Registrar nuevo usuario")
        println("3 - Salir")
        print("Seleccione una opción: ")

        when (scanner.nextInt()) {
            1 -> {
                scanner.nextLine()
                print("Usuario: ")
                val username = scanner.nextLine()
                print("Contraseña: ")
                val password = scanner.nextLine()

                if (userController.validarUsuario(username, password)) {
                    menuPrincipal(username, celularController, ventaController, userController, scanner)
                } else {
                    println("Usuario o contraseña incorrectos")
                }
            }
            2 -> registrarUsuario(userController, scanner)
            3 -> {
                println("Saliendo...")
                return
            }
            else -> println("Opción inválida")
        }
    }
}

fun registrarUsuario(userController: UserController, scanner: Scanner) {
    scanner.nextLine()
    println("\n--- REGISTRO DE USUARIO ---")
    print("Nuevo usuario: ")
    val username = scanner.nextLine()
    print("Contraseña: ")
    val password = scanner.nextLine()
    print("Pregunta de seguridad: ")
    val pregunta = scanner.nextLine()
    print("Respuesta de seguridad: ")
    val respuesta = scanner.nextLine()

    val usuario = Usuario(username, password, pregunta, respuesta)
    if (userController.agregarUsuario(usuario)) {
        println("Usuario registrado exitosamente")
    }
}

fun menuPrincipal(username: String, celularController: CelularController, ventaController: VentaController,
                  userController: UserController, scanner: Scanner) {
    while (true) {
        println("\n--- MENÚ PRINCIPAL (Usuario: $username) ---")
        println("1 - Gestión de Celulares")
        println("2 - Gestión de Ventas")
        println("3 - Gestión de Usuarios")
        println("4 - Reportes")
        println("5 - Cerrar sesión")
        print("Seleccione una opción: ")

        when (scanner.nextInt()) {
            1 -> menuCelulares(celularController, scanner)
            2 -> menuVentas(ventaController, celularController, scanner)
            3 -> menuUsuarios(username, userController, scanner)
            4 -> menuReportes(celularController, ventaController, scanner)
            5 -> return
            else -> println("Opción inválida")
        }
    }
}

fun menuCelulares(celularController: CelularController, scanner: Scanner) {
    while (true) {
        println("\n--- GESTIÓN DE CELULARES ---")
        println("1 - Agregar celular")
        println("2 - Buscar celular por ID")
        println("3 - Actualizar celular")
        println("4 - Eliminar celular")
        println("5 - Listar todos los celulares")
        println("6 - Volver")
        print("Seleccione una opción: ")

        when (scanner.nextInt()) {
            1 -> agregarCelular(celularController, scanner)
            2 -> buscarCelular(celularController, scanner)
            3 -> actualizarCelular(celularController, scanner)
            4 -> eliminarCelular(celularController, scanner)
            5 -> celularController.listarCelulares()
            6 -> return
            else -> println("Opción inválida")
        }
    }
}

fun agregarCelular(celularController: CelularController, scanner: Scanner) {
    scanner.nextLine()
    println("\n--- AGREGAR CELULAR ---")
    print("ID: ")
    val id = scanner.nextInt()
    scanner.nextLine()
    print("Marca: ")
    val marca = scanner.nextLine()
    print("Modelo: ")
    val modelo = scanner.nextLine()
    print("Precio: ")
    val precio = scanner.nextDouble()
    print("Almacenamiento (GB): ")
    val almacenamiento = scanner.nextInt()
    scanner.nextLine()
    print("Sistema Operativo: ")
    val so = scanner.nextLine()

    val celular = Celular(id, marca, modelo, precio, almacenamiento, so)
    if (celularController.agregarCelular(celular)) {
        println("Celular agregado exitosamente")
    }
}

fun buscarCelular(celularController: CelularController, scanner: Scanner) {
    print("Ingrese ID a buscar: ")
    val id = scanner.nextInt()
    val celular = celularController.buscarCelularPorId(id)
    if (celular != null) {
        println("Celular encontrado: $celular")
    } else {
        println("Celular no encontrado")
    }
}

fun actualizarCelular(celularController: CelularController, scanner: Scanner) {
    print("Ingrese ID del celular a actualizar: ")
    val id = scanner.nextInt()
    val celularExistente = celularController.buscarCelularPorId(id)

    if (celularExistente == null) {
        println("Celular no encontrado")
        return
    }

    scanner.nextLine()
    println("Celular actual: $celularExistente")
    println("Ingrese nuevos datos (deje vacío para mantener actual):")

    print("Marca (actual: ${celularExistente.marca}): ")
    val marca = scanner.nextLine().ifEmpty { celularExistente.marca }

    print("Modelo (actual: ${celularExistente.modelo}): ")
    val modelo = scanner.nextLine().ifEmpty { celularExistente.modelo }

    print("Precio (actual: ${celularExistente.precio}): ")
    val precioInput = scanner.nextLine()
    val precio = if (precioInput.isEmpty()) celularExistente.precio else precioInput.toDouble()

    print("Almacenamiento (actual: ${celularExistente.almacenamiento}): ")
    val almacenamientoInput = scanner.nextLine()
    val almacenamiento = if (almacenamientoInput.isEmpty()) celularExistente.almacenamiento else almacenamientoInput.toInt()

    print("Sistema Operativo (actual: ${celularExistente.sistemaOperativo}): ")
    val so = scanner.nextLine().ifEmpty { celularExistente.sistemaOperativo }

    val nuevoCelular = Celular(id, marca, modelo, precio, almacenamiento, so)
    if (celularController.actualizarCelular(id, nuevoCelular)) {
        println("Celular actualizado exitosamente")
    } else {
        println("Error al actualizar celular")
    }
}

fun eliminarCelular(celularController: CelularController, scanner: Scanner) {
    print("Ingrese ID a eliminar: ")
    val id = scanner.nextInt()
    if (celularController.eliminarCelular(id)) {
        println("Celular eliminado exitosamente")
    } else {
        println("Celular no encontrado")
    }
}

fun menuVentas(ventaController: VentaController, celularController: CelularController, scanner: Scanner) {
    while (true) {
        println("\n--- GESTIÓN DE VENTAS ---")
        println("1 - Agregar venta")
        println("2 - Buscar venta por ID")
        println("3 - Actualizar venta")
        println("4 - Eliminar venta")
        println("5 - Listar todas las ventas")
        println("6 - Volver")
        print("Seleccione una opción: ")

        when (scanner.nextInt()) {
            1 -> agregarVenta(ventaController, celularController, scanner)
            2 -> buscarVenta(ventaController, scanner)
            3 -> actualizarVenta(ventaController, scanner)
            4 -> eliminarVenta(ventaController, scanner)
            5 -> ventaController.listarVentas()
            6 -> return
            else -> println("Opción inválida")
        }
    }
}

fun agregarVenta(ventaController: VentaController, celularController: CelularController, scanner: Scanner) {
    scanner.nextLine()
    println("\n--- AGREGAR VENTA ---")
    print("ID Venta: ")
    val id = scanner.nextInt()
    print("ID Celular: ")
    val idCelular = scanner.nextInt()
    scanner.nextLine()

    // Verificar que el celular existe
    if (celularController.buscarCelularPorId(idCelular) == null) {
        println("Error: No existe un celular con ID $idCelular")
        return
    }

    print("Fecha Venta (dd/mm/aaaa): ")
    val fecha = scanner.nextLine()
    print("Precio Venta: ")
    val precio = scanner.nextDouble()
    scanner.nextLine()
    print("Vendedor: ")
    val vendedor = scanner.nextLine()
    print("Método de Pago: ")
    val metodoPago = scanner.nextLine()

    val venta = Venta(id, idCelular, fecha, precio, vendedor, metodoPago)
    if (ventaController.agregarVenta(venta)) {
        println("Venta agregada exitosamente")
    }
}

fun buscarVenta(ventaController: VentaController, scanner: Scanner) {
    print("Ingrese ID a buscar: ")
    val id = scanner.nextInt()
    val venta = ventaController.buscarVentaPorId(id)
    if (venta != null) {
        println("Venta encontrada: $venta")
    } else {
        println("Venta no encontrada")
    }
}

fun actualizarVenta(ventaController: VentaController, scanner: Scanner) {
    print("Ingrese ID de la venta a actualizar: ")
    val id = scanner.nextInt()
    val ventaExistente = ventaController.buscarVentaPorId(id)

    if (ventaExistente == null) {
        println("Venta no encontrada")
        return
    }

    scanner.nextLine()
    println("Venta actual: $ventaExistente")
    println("Ingrese nuevos datos (deje vacío para mantener actual):")

    print("ID Celular (actual: ${ventaExistente.idCelular}): ")
    val idCelularInput = scanner.nextLine()
    val idCelular = if (idCelularInput.isEmpty()) ventaExistente.idCelular else idCelularInput.toInt()

    print("Fecha Venta (actual: ${ventaExistente.fechaVenta}): ")
    val fecha = scanner.nextLine().ifEmpty { ventaExistente.fechaVenta }

    print("Precio Venta (actual: ${ventaExistente.precioVenta}): ")
    val precioInput = scanner.nextLine()
    val precio = if (precioInput.isEmpty()) ventaExistente.precioVenta else precioInput.toDouble()

    print("Vendedor (actual: ${ventaExistente.vendedor}): ")
    val vendedor = scanner.nextLine().ifEmpty { ventaExistente.vendedor }

    print("Método de Pago (actual: ${ventaExistente.metodoPago}): ")
    val metodoPago = scanner.nextLine().ifEmpty { ventaExistente.metodoPago }

    val nuevaVenta = Venta(id, idCelular, fecha, precio, vendedor, metodoPago)
    if (ventaController.actualizarVenta(id, nuevaVenta)) {
        println("Venta actualizada exitosamente")
    } else {
        println("Error al actualizar venta")
    }
}

fun eliminarVenta(ventaController: VentaController, scanner: Scanner) {
    print("Ingrese ID a eliminar: ")
    val id = scanner.nextInt()
    if (ventaController.eliminarVenta(id)) {
        println("Venta eliminada exitosamente")
    } else {
        println("Venta no encontrada")
    }
}

fun menuUsuarios(username: String, userController: UserController, scanner: Scanner) {
    while (true) {
        println("\n--- GESTIÓN DE USUARIOS ---")
        println("1 - Mostrar usuarios")
        println("2 - Actualizar mi contraseña")
        println("3 - Eliminar mi usuario")
        println("4 - Volver")
        print("Seleccione una opción: ")

        when (scanner.nextInt()) {
            1 -> userController.mostrarUsuarios()
            2 -> actualizarPassword(username, userController, scanner)
            3 -> eliminarUsuario(username, userController, scanner)
            4 -> return
            else -> println("Opción inválida")
        }
    }
}

fun actualizarPassword(username: String, userController: UserController, scanner: Scanner) {
    scanner.nextLine()
    val pregunta = userController.obtenerPreguntaSeguridad(username)
    if (pregunta == null) {
        println("Usuario no encontrado")
        return
    }

    println("Pregunta de seguridad: $pregunta")
    print("Respuesta: ")
    val respuesta = scanner.nextLine()
    print("Nueva contraseña: ")
    val nuevaPassword = scanner.nextLine()

    if (userController.actualizarPassword(username, nuevaPassword, respuesta)) {
        println("Contraseña actualizada exitosamente")
    } else {
        println("Respuesta de seguridad incorrecta")
    }
}

fun eliminarUsuario(username: String, userController: UserController, scanner: Scanner) {
    scanner.nextLine()
    print("Confirme su contraseña para eliminar usuario: ")
    val password = scanner.nextLine()

    if (userController.eliminarUsuario(username, password)) {
        println("Usuario eliminado exitosamente")
        return
    } else {
        println("Contraseña incorrecta o usuario no encontrado")
    }
}

fun menuReportes(celularController: CelularController, ventaController: VentaController, scanner: Scanner) {
    while (true) {
        println("\n--- REPORTES ---")
        println("1 - Reportes de Celulares")
        println("2 - Reportes de Ventas")
        println("3 - Volver")
        print("Seleccione una opción: ")

        when (scanner.nextInt()) {
            1 -> menuReportesCelulares(celularController, scanner)
            2 -> menuReportesVentas(ventaController, scanner)
            3 -> return
            else -> println("Opción inválida")
        }
    }
}

fun menuReportesCelulares(celularController: CelularController, scanner: Scanner) {
    while (true) {
        println("\n--- REPORTES DE CELULARES ---")
        println("1 - Gráfico de Barras - Precios")
        println("2 - Gráfico de Líneas - Precios")
        println("3 - Gráfico de Torta - Rangos de Precio")
        println("4 - Volver")
        print("Seleccione una opción: ")

        when (scanner.nextInt()) {
            1 -> celularController.generarReporteBarrasPrecios()
            2 -> celularController.generarReporteLineasPrecios()
            3 -> celularController.generarReporteTortaPrecios()
            4 -> return
            else -> println("Opción inválida")
        }
    }
}

fun menuReportesVentas(ventaController: VentaController, scanner: Scanner) {
    while (true) {
        println("\n--- REPORTES DE VENTAS ---")
        println("1 - Gráfico de Barras - Precios")
        println("2 - Gráfico de Líneas - Precios")
        println("3 - Gráfico de Torta - Rangos de Precio")
        println("4 - Volver")
        print("Seleccione una opción: ")

        when (scanner.nextInt()) {
            1 -> ventaController.generarReporteBarrasPrecios()
            2 -> ventaController.generarReporteLineasPrecios()
            3 -> ventaController.generarReporteTortaPrecios()
            4 -> return
            else -> println("Opción inválida")
        }
    }
}