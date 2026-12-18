package cl.duoc.app2;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import cl.duoc.app2.controller.UsuarioController;
import cl.duoc.app2.repository.UsuarioRepository;
import cl.duoc.app2.services.UsuarioServices;

@SpringBootTest
class App2ApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private UsuarioController usuarioController;

    @Autowired
    private UsuarioServices usuarioServices;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void contextLoads() {
        assertNotNull(context);
        assertNotNull(usuarioController);
        assertNotNull(usuarioServices);
        assertNotNull(usuarioRepository);
    }
}