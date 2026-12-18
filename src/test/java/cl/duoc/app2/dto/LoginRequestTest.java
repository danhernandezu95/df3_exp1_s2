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

public class LoginRequestTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void constructorVacioYSetters_deberianFuncionarCorrectamente() {
        LoginRequest request = new LoginRequest();
        request.setUsername("juan123");
        request.setPassword("claveSegura");

        assertEquals("juan123", request.getUsername());
        assertEquals("claveSegura", request.getPassword());
    }

    @Test
    void constructorConArgumentosYBuilder_deberianSerIguales() {
        LoginRequest req1 = new LoginRequest("juan123", "claveSegura");
        LoginRequest req2 = LoginRequest.builder()
                .username("juan123")
                .password("claveSegura")
                .build();

        assertEquals(req1, req2);
        assertEquals(req1.hashCode(), req2.hashCode());
        assertNotNull(req1.toString());
    }

    @Test
    void validacion_cuandoDatosSonValidos_noDebeTenerErrores() {
        LoginRequest request = new LoginRequest("juan123", "claveSegura");

        var violaciones = validator.validate(request);

        assertTrue(violaciones.isEmpty());
    }

    @Test
    void validacion_cuandoUsernameEstaVacio_debeRetornarMensajeDeError() {
        LoginRequest request = new LoginRequest("", "claveSegura");

        var violaciones = validator.validate(request);

        assertFalse(violaciones.isEmpty());
        assertEquals(1, violaciones.size());
        assertEquals("debe ingresar nombre de usuario", violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoPasswordEstaVacio_debeRetornarMensajeDeError() {
        LoginRequest request = new LoginRequest("juan123", "   ");

        var violaciones = validator.validate(request);

        assertFalse(violaciones.isEmpty());
        assertEquals(1, violaciones.size());
        assertEquals("debe ingresar contraseña", violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoAmbosCamposSonNulos_debeRetornarDosErrores() {
        LoginRequest request = new LoginRequest(null, null);

        var violaciones = validator.validate(request);

        assertEquals(2, violaciones.size());
    }
}