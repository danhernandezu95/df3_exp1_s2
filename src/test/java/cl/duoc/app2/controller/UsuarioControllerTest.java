package cl.duoc.app2.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import cl.duoc.app2.dto.LoginRequest;
import cl.duoc.app2.dto.RecuperarRequest;
import cl.duoc.app2.dto.UsuarioRequest;
import cl.duoc.app2.dto.UsuarioResponse;
import cl.duoc.app2.services.UsuarioServices;

@ExtendWith(MockitoExtension.class)
public class UsuarioControllerTest {

    @Mock
    private UsuarioServices usuarioServices;

    @InjectMocks
    private UsuarioController usuarioController;

    private UsuarioResponse usuarioResponse;
    private UsuarioRequest usuarioRequest;

    @BeforeEach
    void setUp() {
        usuarioResponse = new UsuarioResponse();
        usuarioRequest = new UsuarioRequest();
    }

    @Test
    void testEndpoint() {
        ResponseEntity<?> response = usuarioController.test();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("prueba", response.getBody());
    }

    @Test
    void getUsuarios_deberiaRetornarListaYStatusOk() {
        when(usuarioServices.getAllUsuario()).thenReturn(List.of(usuarioResponse));

        ResponseEntity<List<UsuarioResponse>> response = usuarioController.getUsuarios();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void getLogin_deberiaRetornarMapaYStatusOk() {
        LoginRequest loginRequest = new LoginRequest();
        Map<String, UsuarioResponse> respuestaMock = new HashMap<>();
        respuestaMock.put("usuario", usuarioResponse);

        when(usuarioServices.login(any(LoginRequest.class))).thenReturn(respuestaMock);

        ResponseEntity<Map<String, UsuarioResponse>> response = usuarioController.getLogin(loginRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(usuarioResponse, response.getBody().get("usuario"));
    }

    @Test
    void getUsuarioById_deberiaRetornarUsuarioYStatusOk() {
        when(usuarioServices.getUsuarioById(anyLong())).thenReturn(usuarioResponse);

        ResponseEntity<UsuarioResponse> response = usuarioController.getUsuarioById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(usuarioResponse, response.getBody());
    }

    @Test
    void createUsuario_deberiaRetornarUsuarioCreadoYStatusOk() {
        when(usuarioServices.createUsuario(any(UsuarioRequest.class))).thenReturn(usuarioResponse);

        ResponseEntity<UsuarioResponse> response = usuarioController.createUsuario(usuarioRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(usuarioResponse, response.getBody());
    }

    @Test
    void updateUsuario_deberiaRetornarUsuarioActualizadoYStatusOk() {
        when(usuarioServices.updateUsuario(any(UsuarioRequest.class))).thenReturn(usuarioResponse);

        ResponseEntity<UsuarioResponse> response = usuarioController.updateUsuario(usuarioRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(usuarioResponse, response.getBody());
    }

    @Test
    void deleteUsuario_deberiaRetornarTrueYStatusOk() {
        when(usuarioServices.deleteUsuario(anyLong())).thenReturn(true);

        ResponseEntity<?> response = usuarioController.deleteUsuario(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody());
    }

    @Test
    void recuperarPassword_deberiaRetornarPasswordYStatusOk() {
        RecuperarRequest recuperarRequest = new RecuperarRequest();
        recuperarRequest.setUsername("usuarioPrueba");

        when(usuarioServices.recuperarPassword(anyString())).thenReturn("claveSecreta123");

        ResponseEntity<Map<String, String>> response = usuarioController.recuperarPassword(recuperarRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("claveSecreta123", response.getBody().get("password"));
    }
}