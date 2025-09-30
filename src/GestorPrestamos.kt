class GestorPrestamos {
    private val catalogo: MutableList<Libro> = mutableListOf()

    fun agregar(libro: Libro) { catalogo.add(libro) }
    fun listar(): List<Libro> = catalogo.toList()

    fun solicitarPrestamo(libro: Libro, tipo: TipoUsuario, dias: Int): EstadoPrestamo {
        if (!libro.esPrestable() || dias <= 0) return ErrorEstado("No prestable o días inválidos")
        return EnPrestamo()
    }

    fun devolver(): EstadoPrestamo = Devuelto()
}
