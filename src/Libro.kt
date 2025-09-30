open class Libro(
    val titulo: String,
    val autor: String,
    val precioBase: Int,
    val diasPrestamo: Int,
    val categoria: String? = null
) {
    open fun esPrestable(): Boolean = true
    open fun descripcion(): String = "$titulo — $autor"
    open fun subtotal(): Int = precioBase
}
