class LibroDigital(
    titulo: String,
    autor: String,
    precioBase: Int,
    diasPrestamo: Int,
    val drm: Boolean?,
    categoria: String? = null) : Libro(titulo, autor, precioBase, diasPrestamo, categoria) {

    override fun esPrestable(): Boolean = drm != false
}
