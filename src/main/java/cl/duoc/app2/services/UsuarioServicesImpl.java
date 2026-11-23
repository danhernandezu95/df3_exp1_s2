package cl.duoc.app2.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import cl.duoc.app2.dto.LoginRequest;
import cl.duoc.app2.dto.UsuarioRequest;
import cl.duoc.app2.dto.UsuarioResponse;
import cl.duoc.app2.model.UsuarioEntity;
import cl.duoc.app2.repository.UsuarioRepository;

@Service 
public class UsuarioServicesImpl implements UsuarioServices {
    @Autowired 
    UsuarioRepository usuarioRepository;

    @Override 
    public List<UsuarioResponse> getAllUsuario() {
        return usuarioRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override 
    public UsuarioResponse getUsuarioById(Long id) {
        return usuarioRepository.findById(id).map(this::toDTO).get();
    }

    
    @Override
    public UsuarioResponse createUsuario(UsuarioRequest nuevo) {

        if (usuarioRepository.existsByUsernameIgnoreCase(nuevo.getUsername().trim())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El nombre de usuario ya está registrado"
            );
        }

        nuevo.setUsername(nuevo.getUsername().trim());

        UsuarioEntity usuario = toEntity(nuevo);

        usuario.setId(null);

        return toDTO(usuarioRepository.saveAndFlush(usuario));
    }

    @Override 
    public UsuarioResponse updateUsuario(UsuarioRequest nuevo) {
        return toDTO(usuarioRepository.saveAndFlush(toEntity(nuevo)));
    }

    @Override 
    public Map<String, UsuarioResponse> login(LoginRequest datos) {
        UsuarioEntity u = new UsuarioEntity();
        u.setUsername(datos.getUsername());
        u.setPassword(datos.getPassword());
        
        Optional<UsuarioEntity> ret = usuarioRepository.findOne(Example.of(u));
        
        Map<String, UsuarioResponse> respuesta = new HashMap<>();
        
        if (ret.isPresent()) {
            // Agrega el DTO bajo la clave "usuario" para que Angular lea respuesta.usuario
            respuesta.put("usuario", toDTO(ret.get()));
            return respuesta;
        } else {
            // Opcional: si prefieres devolver null o lanzar error 401
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrectos");
        }
    }


    @Override 
    public boolean deleteUsuario(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        
        return false;
    }

    @Override
    public String recuperarPassword(String username) {
        UsuarioEntity filtro = new UsuarioEntity();
        filtro.setUsername(username);

        Optional<UsuarioEntity> usuarioOpt = usuarioRepository.findOne(Example.of(filtro));

        if (usuarioOpt.isPresent()) {
            return usuarioOpt.get().getPassword();
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
    }

    UsuarioResponse toDTO(UsuarioEntity Usuario) {
        return new UsuarioResponse (Usuario.getId(), Usuario.getUsername(), Usuario.getPassword(),
    Usuario.getRole());
    }

    UsuarioEntity toEntity(UsuarioRequest Usuario) {
        return new UsuarioEntity(Usuario.getId(), Usuario.getUsername(), Usuario.getPassword(),
    Usuario.getRole());
    }
}