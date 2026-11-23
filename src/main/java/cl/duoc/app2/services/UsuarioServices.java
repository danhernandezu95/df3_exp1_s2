package cl.duoc.app2.services;

import java.util.List;
import java.util.Map;

import cl.duoc.app2.dto.LoginRequest;
import cl.duoc.app2.dto.UsuarioRequest;
import cl.duoc.app2.dto.UsuarioResponse;

public interface UsuarioServices {
    List<UsuarioResponse> getAllUsuario();
    UsuarioResponse getUsuarioById(Long id);
    UsuarioResponse createUsuario(UsuarioRequest nuevo);
    UsuarioResponse updateUsuario(UsuarioRequest nuevo);
    boolean deleteUsuario(Long usuarioId);
    Map<String, UsuarioResponse> login(LoginRequest datos);
    String recuperarPassword(String username);
}
