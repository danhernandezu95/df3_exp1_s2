package cl.duoc.app2.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.app2.dto.LoginRequest;
import cl.duoc.app2.dto.RecuperarRequest;
import cl.duoc.app2.dto.UsuarioRequest;
import cl.duoc.app2.dto.UsuarioResponse;
import cl.duoc.app2.services.UsuarioServices;
import jakarta.validation.Valid;

import java.util.Map;

@RestController  
@RequestMapping ("/foro/usuario")
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioController {

    @Autowired 
    UsuarioServices usuarioServices;

    public UsuarioController() {}

    @GetMapping("/test")
    public ResponseEntity<?> test() {
        System.out.println("prueba");
        return ResponseEntity.ok("prueba");
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> getUsuarios() {
        return ResponseEntity.ok(usuarioServices.getAllUsuario());
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, UsuarioResponse>> getLogin (@Valid @RequestBody LoginRequest datos) {
        return ResponseEntity.ok(usuarioServices.login(datos));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> getUsuarioById (@PathVariable Long id) {
        return ResponseEntity.ok(usuarioServices.getUsuarioById(id));
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> createUsuario (@Valid @RequestBody UsuarioRequest usuario) {
        return ResponseEntity.ok(usuarioServices.createUsuario(usuario));
    }

    @PutMapping
    public ResponseEntity<UsuarioResponse> updateUsuario (@Valid @RequestBody UsuarioRequest usuario) {
        return ResponseEntity.ok(usuarioServices.updateUsuario(usuario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUsuario (@PathVariable Long id) {
        return ResponseEntity.ok(usuarioServices.deleteUsuario(id));
    }

    @PostMapping("/recuperar")
    public ResponseEntity<Map<String, String>> recuperarPassword(@Valid @RequestBody RecuperarRequest request) {
        String password = usuarioServices.recuperarPassword(request.getUsername());
        
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("password", password);
        
        return ResponseEntity.ok(respuesta);
    }
    
}