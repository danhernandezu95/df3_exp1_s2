package cl.duoc.app2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.duoc.app2.model.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    boolean existsByUsernameIgnoreCase(String username);
}