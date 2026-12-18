package cl.mcmovil.care

import cl.mcmovil.care.model.DemoCredentials
import org.junit.Assert.assertEquals
import org.junit.Test

class DemoCredentialsTest {
    @Test fun clienteTieneCredencialesDeDemo() {
        assertEquals("cliente" to "Cliente123", DemoCredentials.forRole("Cliente"))
    }

    @Test fun tecnicoTieneCredencialesDeDemo() {
        assertEquals("tecnico" to "Tecnico123", DemoCredentials.forRole("Técnico"))
    }

    @Test fun recepcionistaTieneCredencialesDeDemo() {
        assertEquals("recepcion" to "Recepcion123", DemoCredentials.forRole("Recepcionista"))
    }

    @Test fun administradorTieneCredencialesDeDemo() {
        assertEquals("admin" to "Admin123", DemoCredentials.forRole("Administrador"))
    }

    @Test fun rolDesconocidoNoRecibeCredencialesDeAdministrador() {
        assertEquals("" to "", DemoCredentials.forRole("Desconocido"))
    }
}
