// LibroFisico.kt
class LibroFisico(
    titulo: String,
    autor: String,
    precioBase: Int,
    diasPrestamo: Int,
    val esReferencia: Boolean,
    categoria: String? = null
) : Libro(titulo, autor, precioBase, diasPrestamo, categoria) {

    override fun esPrestable(): Boolean = !esReferencia

    override fun descripcion(): String {
        val tipo = if (esReferencia) "Referencia" else "Préstamo"
        return "${super.descripcion()} [$tipo]"
    }
}
