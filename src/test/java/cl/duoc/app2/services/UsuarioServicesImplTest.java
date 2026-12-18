package cl.duoc.app2.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import cl.duoc.app2.dto.LoginRequest;
import cl.duoc.app2.dto.UsuarioRequest;
import cl.duoc.app2.model.UsuarioEntity;
import cl.duoc.app2.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
public class UsuarioServicesImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServicesImpl usuarioServices;

    private UsuarioEntity usuarioEntity;
    private UsuarioRequest usuarioRequest;

    @BeforeEach
    void setUp() {
        usuarioEntity = new UsuarioEntity(1L, "juan123", "Abc123!", "ADMIN");
        usuarioRequest = new UsuarioRequest(1L, "juan123", "Abc123!", "ADMIN");
    }

    @Test
    void getAllUsuario_cuandoExistenUsuarios_deberiaRetornarListaDTO() {
        when(usuarioRepository.findAll()).thenReturn(List.of(usuarioEntity));

        var resultado = usuarioServices.getAllUsuario();

        assertEquals(1, resultado.size());
        assertEquals(1L, resultado.get(0).getId());
        assertEquals("juan123", resultado.get(0).getUsername());
        assertEquals("Abc123!", resultado.get(0).getPassword());
        assertEquals("ADMIN", resultado.get(0).getRole());
    }

    @Test
    void getAllUsuario_cuandoNoExistenUsuarios_deberiaRetornarListaVacia() {
        when(usuarioRepository.findAll()).thenReturn(List.of());

        var resultado = usuarioServices.getAllUsuario();

        assertTrue(resultado.isEmpty());
    }

    @Test
    void getUsuarioById_cuandoExiste_deberiaRetornarDTO() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioEntity));

        var resultado = usuarioServices.getUsuarioById(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("juan123", resultado.getUsername());
        assertEquals("Abc123!", resultado.getPassword());
        assertEquals("ADMIN", resultado.getRole());
    }

    @Test
    void getUsuarioById_cuandoNoExiste_deberiaLanzarNoSuchElementException() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> usuarioServices.getUsuarioById(99L));
    }

    @Test
    void createUsuario_cuandoNoExiste_deberiaRecortarUsernameLimpiarIdYGuardar() {
        usuarioRequest.setId(99L);
        usuarioRequest.setUsername("  juan123  ");

        when(usuarioRepository.existsByUsernameIgnoreCase("juan123")).thenReturn(false);
        when(usuarioRepository.saveAndFlush(any(UsuarioEntity.class))).thenReturn(usuarioEntity);

        var resultado = usuarioServices.createUsuario(usuarioRequest);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("juan123", resultado.getUsername());
        assertEquals("juan123", usuarioRequest.getUsername());

        var entityCaptor = ArgumentCaptor.forClass(UsuarioEntity.class);
        verify(usuarioRepository).saveAndFlush(entityCaptor.capture());
        assertNull(entityCaptor.getValue().getId());
        assertEquals("juan123", entityCaptor.getValue().getUsername());
    }

    @Test
    void createUsuario_cuandoUsernameYaExiste_deberiaLanzarConflict() {
        usuarioRequest.setUsername("  juan123  ");
        when(usuarioRepository.existsByUsernameIgnoreCase("juan123")).thenReturn(true);

        var excepcion = assertThrows(ResponseStatusException.class,
                () -> usuarioServices.createUsuario(usuarioRequest));

        assertEquals(HttpStatus.CONFLICT, excepcion.getStatusCode());
        assertEquals("El nombre de usuario ya está registrado", excepcion.getReason());
        verify(usuarioRepository, never()).saveAndFlush(any(UsuarioEntity.class));
    }

    @Test
    void updateUsuario_deberiaGuardarYRetornarDTO() {
        when(usuarioRepository.saveAndFlush(any(UsuarioEntity.class))).thenReturn(usuarioEntity);

        var resultado = usuarioServices.updateUsuario(usuarioRequest);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("juan123", resultado.getUsername());
        assertEquals("Abc123!", resultado.getPassword());
        assertEquals("ADMIN", resultado.getRole());

        var entityCaptor = ArgumentCaptor.forClass(UsuarioEntity.class);
        verify(usuarioRepository).saveAndFlush(entityCaptor.capture());
        assertEquals(1L, entityCaptor.getValue().getId());
    }

    @Test
    @SuppressWarnings("unchecked")
    void login_cuandoCredencialesSonValidas_deberiaRetornarMapaConUsuario() {
        LoginRequest loginRequest = new LoginRequest("juan123", "Abc123!");
        when(usuarioRepository.findOne(any(Example.class))).thenReturn(Optional.of(usuarioEntity));

        var resultado = usuarioServices.login(loginRequest);

        assertNotNull(resultado);
        assertTrue(resultado.containsKey("usuario"));
        assertEquals(1L, resultado.get("usuario").getId());
        assertEquals("juan123", resultado.get("usuario").getUsername());
        assertEquals("ADMIN", resultado.get("usuario").getRole());

        var exampleCaptor = ArgumentCaptor.forClass(Example.class);
        verify(usuarioRepository).findOne(exampleCaptor.capture());
        var filtro = (UsuarioEntity) exampleCaptor.getValue().getProbe();
        assertEquals("juan123", filtro.getUsername());
        assertEquals("Abc123!", filtro.getPassword());
    }

    @Test
    @SuppressWarnings("unchecked")
    void login_cuandoCredencialesSonInvalidas_deberiaLanzarUnauthorized() {
        LoginRequest loginRequest = new LoginRequest("juan123", "claveMala");
        when(usuarioRepository.findOne(any(Example.class))).thenReturn(Optional.empty());

        var excepcion = assertThrows(ResponseStatusException.class,
                () -> usuarioServices.login(loginRequest));

        assertEquals(HttpStatus.UNAUTHORIZED, excepcion.getStatusCode());
        assertEquals("Usuario o contraseña incorrectos", excepcion.getReason());
    }

    @Test
    void deleteUsuario_cuandoExiste_deberiaEliminarYRetornarTrue() {
        when(usuarioRepository.existsById(1L)).thenReturn(true);

        boolean resultado = usuarioServices.deleteUsuario(1L);

        assertTrue(resultado);
        verify(usuarioRepository).deleteById(1L);
    }

    @Test
    void deleteUsuario_cuandoNoExiste_deberiaRetornarFalse() {
        when(usuarioRepository.existsById(99L)).thenReturn(false);

        boolean resultado = usuarioServices.deleteUsuario(99L);

        assertFalse(resultado);
        verify(usuarioRepository, never()).deleteById(anyLong());
    }

    @Test
    @SuppressWarnings("unchecked")
    void recuperarPassword_cuandoExiste_deberiaRetornarPassword() {
        when(usuarioRepository.findOne(any(Example.class))).thenReturn(Optional.of(usuarioEntity));

        String password = usuarioServices.recuperarPassword("juan123");

        assertEquals("Abc123!", password);

        var exampleCaptor = ArgumentCaptor.forClass(Example.class);
        verify(usuarioRepository).findOne(exampleCaptor.capture());
        var filtro = (UsuarioEntity) exampleCaptor.getValue().getProbe();
        assertEquals("juan123", filtro.getUsername());
        assertNull(filtro.getPassword());
    }

    @Test
    @SuppressWarnings("unchecked")
    void recuperarPassword_cuandoNoExiste_deberiaLanzarNotFound() {
        when(usuarioRepository.findOne(any(Example.class))).thenReturn(Optional.empty());

        var excepcion = assertThrows(ResponseStatusException.class,
                () -> usuarioServices.recuperarPassword("inexistente"));

        assertEquals(HttpStatus.NOT_FOUND, excepcion.getStatusCode());
        assertEquals("Usuario no encontrado", excepcion.getReason());
    }
}