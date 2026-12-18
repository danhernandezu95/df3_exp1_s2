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

public class UsuarioRequestTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private UsuarioRequest crearUsuarioValido() {
        return new UsuarioRequest(1L, "juan123", "Abc123!", "ADMIN");
    }

    @Test
    void constructorVacioYSetters_deberianFuncionarCorrectamente() {
        UsuarioRequest request = new UsuarioRequest();
        request.setId(1L);
        request.setUsername("juan123");
        request.setPassword("Abc123!");
        request.setRole("ADMIN");

        assertEquals(1L, request.getId());
        assertEquals("juan123", request.getUsername());
        assertEquals("Abc123!", request.getPassword());
        assertEquals("ADMIN", request.getRole());
    }

    @Test
    void constructorConArgumentosYBuilder_deberianSerIguales() {
        UsuarioRequest req1 = crearUsuarioValido();
        UsuarioRequest req2 = UsuarioRequest.builder()
                .id(1L)
                .username("juan123")
                .password("Abc123!")
                .role("ADMIN")
                .build();

        assertEquals(req1, req2);
        assertEquals(req1.hashCode(), req2.hashCode());
        assertNotNull(req1.toString());
    }

    @Test
    void validacion_cuandoDatosSonValidos_noDebeTenerErrores() {
        UsuarioRequest request = crearUsuarioValido();

        var violaciones = validator.validate(request);

        assertTrue(violaciones.isEmpty());
    }

    @Test
    void validacion_cuandoIdEsCero_noDebeTenerErrores() {
        UsuarioRequest request = crearUsuarioValido();
        request.setId(0L);

        var violaciones = validator.validate(request);

        assertTrue(violaciones.isEmpty());
    }

    @Test
    void validacion_cuandoIdEsNegativo_debeRetornarMensajeDeError() {
        UsuarioRequest request = crearUsuarioValido();
        request.setId(-1L);

        var violaciones = validator.validate(request);

        assertEquals(1, violaciones.size());
        assertEquals("El ID debe ser mayor o igual a cero", violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoUsernameEsNulo_debeRetornarMensajeDeError() {
        UsuarioRequest request = crearUsuarioValido();
        request.setUsername(null);

        var violaciones = validator.validate(request);

        assertEquals(1, violaciones.size());
        assertEquals("Debe ingresar nombre de usuario", violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoUsernameEsMuyCorto_debeRetornarMensajeDeError() {
        UsuarioRequest request = crearUsuarioValido();
        request.setUsername("abc");

        var violaciones = validator.validate(request);

        assertEquals(1, violaciones.size());
        assertEquals("El usuario debe tener al menos 4 caracteres", violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoPasswordEsNula_debeRetornarMensajeDeError() {
        UsuarioRequest request = crearUsuarioValido();
        request.setPassword(null);

        var violaciones = validator.validate(request);

        assertEquals(1, violaciones.size());
        assertEquals("Debe ingresar contraseña", violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoPasswordEsMuyCorta_debeRetornarMensajeDeSize() {
        UsuarioRequest request = crearUsuarioValido();
        request.setPassword("Ab1!");

        var violaciones = validator.validate(request);

        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream()
                .anyMatch(v -> v.getMessage().equals("La contraseña debe tener entre 6 y 12 caracteres")));
    }

    @Test
    void validacion_cuandoPasswordEsMuyLarga_debeRetornarMensajeDeSize() {
        UsuarioRequest request = crearUsuarioValido();
        request.setPassword("Abcdef123456!");

        var violaciones = validator.validate(request);

        assertFalse(violaciones.isEmpty());
        assertTrue(violaciones.stream()
                .anyMatch(v -> v.getMessage().equals("La contraseña debe tener entre 6 y 12 caracteres")));
    }

    @Test
    void validacion_cuandoPasswordNoTieneCaracterEspecial_debeRetornarMensajeDePatron() {
        UsuarioRequest request = crearUsuarioValido();
        request.setPassword("Abc12345");

        var violaciones = validator.validate(request);

        assertEquals(1, violaciones.size());
        assertEquals("La contraseña debe contener letras, números y caracteres especiales",
                violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoPasswordNoTieneNumero_debeRetornarMensajeDePatron() {
        UsuarioRequest request = crearUsuarioValido();
        request.setPassword("Abcdef!@");

        var violaciones = validator.validate(request);

        assertEquals(1, violaciones.size());
        assertEquals("La contraseña debe contener letras, números y caracteres especiales",
                violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoPasswordNoTieneLetra_debeRetornarMensajeDePatron() {
        UsuarioRequest request = crearUsuarioValido();
        request.setPassword("123456!@");

        var violaciones = validator.validate(request);

        assertEquals(1, violaciones.size());
        assertEquals("La contraseña debe contener letras, números y caracteres especiales",
                violaciones.iterator().next().getMessage());
    }

    @Test
    void validacion_cuandoRoleEstaVacio_debeRetornarMensajeDeError() {
        UsuarioRequest request = crearUsuarioValido();
        request.setRole("");

        var violaciones = validator.validate(request);

        assertEquals(1, violaciones.size());
        assertEquals("Debe ingresar rol de usuario", violaciones.iterator().next().getMessage());
    }
}