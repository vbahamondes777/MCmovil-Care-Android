package cl.mcmovil.care.model

/** Credenciales ficticias para demostración académica de acceso por rol.
 * No reemplazan un sistema de autenticación seguro en producción.
 */
object DemoCredentials {
    fun forRole(role: String): Pair<String, String> = when (role) {
        "Cliente" -> "cliente" to "Cliente123"
        "Técnico" -> "tecnico" to "Tecnico123"
        "Recepcionista" -> "recepcion" to "Recepcion123"
        "Administrador" -> "admin" to "Admin123"
        else -> "" to ""
    }
}
