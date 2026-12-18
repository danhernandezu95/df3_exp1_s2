package cl.duoc.app2.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

public class RecuperarRequestTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void constructorVacioYSetter_deberianFuncionarCorrectamente() {
        RecuperarRequest request = new RecuperarRequest();
        request.setUsername("juan123");

        assertEquals("juan123", request.getUsername());
    }

    @Test
    void constructorConArgumentosYBuilder_deberianSerIguales() {
        RecuperarRequest req1 = new RecuperarRequest("juan123");
        RecuperarRequest req2 = RecuperarRequest.builder()
                .username("juan123")
                .build();

        assertEquals(req1, req2);
        assertEquals(req1.hashCode(), req2.hashCode());
        assertNotNull(req1.toString());
    }

    @Test
    void validacion_cuandoUsernameEsValido_noDebeTenerErrores() {
        RecuperarRequest request = new RecuperarRequest("juan123");

        var violaciones = validator.validate(request);

        assertTrue(violaciones.isEmpty());
    }

    @Test
    void validacion_cuandoUsernameEstaVacio_debeRetornarMensajeDeError() {
        RecuperarRequest request = new RecuperarRequest("");

        var violaciones = validator.validate(request);

        assertFalse(violaciones.isEmpty());
        assertEquals(1, violaciones.size());
        assertEquals("El nombre de usuario es obligatorio", violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoUsernameSoloTieneEspacios_debeRetornarMensajeDeError() {
        RecuperarRequest request = new RecuperarRequest("   ");

        var violaciones = validator.validate(request);

        assertFalse(violaciones.isEmpty());
        assertEquals(1, violaciones.size());
        assertEquals("El nombre de usuario es obligatorio", violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoUsernameEsNulo_debeRetornarMensajeDeError() {
        RecuperarRequest request = new RecuperarRequest(null);

        var violaciones = validator.validate(request);

        assertFalse(violaciones.isEmpty());
        assertEquals(1, violaciones.size());
        assertEquals("El nombre de usuario es obligatorio", violaciones.iterator().next().getMessage());
    }
}