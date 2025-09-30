// Main.kt
fun main() {
    val libro1 = LibroFisico(
        titulo = "Clean Code",
        autor = "Robert C. Martin",
        precioBase = 18000,
        diasPrestamo = 7,
        esReferencia = false,
        categoria = "Programación"
    )
    val libro2 = LibroFisico(
        titulo = "Diccionario",
        autor = "RAE",
        precioBase = 25000,
        diasPrestamo = 0,
        esReferencia = true,
        categoria = "Referencia"
    )
    val libro3 = LibroDigital(
        titulo = "Kotlin in Action",
        autor = "Jemerov & Isakova",
        precioBase = 22000,
        diasPrestamo = 7,
        drm = true,
        categoria = "Programación"
    )

    val gestor = GestorPrestamos()
    gestor.agregar(libro1)
    gestor.agregar(libro2)
    gestor.agregar(libro3)

    println("=== Catálogo ===")
    gestor.listar().forEachIndexed { i, l ->
        println("${i + 1}. ${l.descripcion()} | Precio: ${l.subtotal()} | Prestable: ${l.esPrestable()}")
    }

    val estado1 = gestor.solicitarPrestamo(libro1, Estudiante(), 5)
    val costo1 = Prestamo(libro1, Estudiante(), 5).costo()
    println("\nSolicitud 1 -> ${libro1.titulo} | Estudiante | Estado=${estado1::class.simpleName} | Costo=$costo1")

    val estado2 = gestor.solicitarPrestamo(libro2, Docente(), 3)
    println("Solicitud 2 -> ${libro2.titulo} | Docente | Estado=${estado2::class.simpleName}")

    val estado3 = gestor.solicitarPrestamo(libro3, Externo(), 7)
    val costo3 = Prestamo(libro3, Externo(), 7).costo()
    println("Solicitud 3 -> ${libro3.titulo} | Externo | Estado=${estado3::class.simpleName} | Costo=$costo3")

    val devuelto = gestor.devolver()
    println("\nDevolución -> Estado=${devuelto::class.simpleName}")
}
