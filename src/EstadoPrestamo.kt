// EstadoPrestamo.kt
sealed class EstadoPrestamo
class Pendiente : EstadoPrestamo()
class EnPrestamo : EstadoPrestamo()
class Devuelto : EstadoPrestamo()
class ErrorEstado(val mensaje: String) : EstadoPrestamo()
