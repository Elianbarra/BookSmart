// Prestamo.kt
class Prestamo(
    val libro: Libro,
    val tipoUsuario: TipoUsuario,
    var diasSolicitados: Int,
    var estado: EstadoPrestamo = Pendiente()
) {
    fun costo(): Int {
        val base = libro.subtotal()
        val desc = (base * tipoUsuario.descuento).toInt()
        return base - desc
    }

    // Ajusta si se define fórmula oficial
    fun multa(diasAtraso: Int): Int = if (diasAtraso > 0) 0 else 0
}
