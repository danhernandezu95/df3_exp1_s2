package cl.duoc.app2.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class UsuarioResponseTest {

    @Test
    void constructorVacio_deberiaInicializarCamposEnNull() {
        UsuarioResponse response = new UsuarioResponse();

        assertNull(response.getId());
        assertNull(response.getUsername());
        assertNull(response.getPassword());
        assertNull(response.getRole());
    }

    @Test
    void constructorVacioYSetters_deberianFuncionarCorrectamente() {
        UsuarioResponse response = new UsuarioResponse();
        response.setId(1L);
        response.setUsername("juan123");
        response.setPassword("Abc123!");
        response.setRole("ADMIN");

        assertEquals(1L, response.getId());
        assertEquals("juan123", response.getUsername());
        assertEquals("Abc123!", response.getPassword());
        assertEquals("ADMIN", response.getRole());
    }

    @Test
    void constructorConArgumentosYBuilder_deberianSerIguales() {
        UsuarioResponse res1 = new UsuarioResponse(1L, "juan123", "Abc123!", "ADMIN");
        UsuarioResponse res2 = UsuarioResponse.builder()
                .id(1L)
                .username("juan123")
                .password("Abc123!")
                .role("ADMIN")
                .build();

        assertEquals(res1, res2);
        assertEquals(res1.hashCode(), res2.hashCode());
    }

    @Test
    void equals_cuandoObjetosSonDiferentes_deberiaRetornarFalse() {
        UsuarioResponse res1 = new UsuarioResponse(1L, "juan123", "Abc123!", "ADMIN");
        UsuarioResponse res2 = new UsuarioResponse(2L, "maria456", "Xyz987#", "USER");

        assertNotEquals(res1, res2);
        assertNotEquals(res1, null);
        assertNotEquals(res1, "otroTipo");
    }

    @Test
    void toString_deberiaIncluirLosDatosDelUsuario() {
        UsuarioResponse response = new UsuarioResponse(1L, "juan123", "Abc123!", "ADMIN");
        String resultado = response.toString();

        assertNotNull(resultado);
        assertTrue(resultado.contains("juan123"));
        assertTrue(resultado.contains("ADMIN"));
    }
}