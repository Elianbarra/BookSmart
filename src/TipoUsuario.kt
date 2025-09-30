sealed class TipoUsuario(val descuento: Double)
class Estudiante : TipoUsuario(0.10)
class Docente : TipoUsuario(0.15)
class Externo : TipoUsuario(0.00)
