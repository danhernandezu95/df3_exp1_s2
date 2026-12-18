package cl.duoc.app2.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class UsuarioEntityTest {

    @Test
    void constructorVacio_deberiaInicializarCamposEnNull() {
        UsuarioEntity entity = new UsuarioEntity();

        assertNull(entity.getId());
        assertNull(entity.getUsername());
        assertNull(entity.getPassword());
        assertNull(entity.getRole());
    }

    @Test
    void constructorVacioYSetters_deberianFuncionarCorrectamente() {
        UsuarioEntity entity = new UsuarioEntity();
        entity.setId(1L);
        entity.setUsername("juan123");
        entity.setPassword("Abc123!");
        entity.setRole("ADMIN");

        assertEquals(1L, entity.getId());
        assertEquals("juan123", entity.getUsername());
        assertEquals("Abc123!", entity.getPassword());
        assertEquals("ADMIN", entity.getRole());
    }

    @Test
    void constructorConArgumentos_deberiaAsignarTodosLosCampos() {
        UsuarioEntity entity = new UsuarioEntity(1L, "juan123", "Abc123!", "ADMIN");

        assertEquals(1L, entity.getId());
        assertEquals("juan123", entity.getUsername());
        assertEquals("Abc123!", entity.getPassword());
        assertEquals("ADMIN", entity.getRole());
    }

    @Test
    void equalsYHashCode_cuandoObjetosSonIguales() {
        UsuarioEntity e1 = new UsuarioEntity(1L, "juan123", "Abc123!", "ADMIN");
        UsuarioEntity e2 = new UsuarioEntity(1L, "juan123", "Abc123!", "ADMIN");

        assertEquals(e1, e1);
        assertEquals(e1, e2);
        assertEquals(e1.hashCode(), e2.hashCode());
    }

    @Test
    void equals_cuandoObjetosSonDiferentes_deberiaRetornarFalse() {
        UsuarioEntity e1 = new UsuarioEntity(1L, "juan123", "Abc123!", "ADMIN");
        UsuarioEntity e2 = new UsuarioEntity(2L, "maria456", "Xyz987#", "USER");

        assertNotEquals(e1, e2);
        assertNotEquals(e1, null);
        assertNotEquals(e1, "otroTipo");
    }

    @Test
    void toString_deberiaIncluirLosDatosDeLaEntidad() {
        UsuarioEntity entity = new UsuarioEntity(1L, "juan123", "Abc123!", "ADMIN");
        String resultado = entity.toString();

        assertNotNull(resultado);
        assertTrue(resultado.contains("juan123"));
        assertTrue(resultado.contains("ADMIN"));
    }
}