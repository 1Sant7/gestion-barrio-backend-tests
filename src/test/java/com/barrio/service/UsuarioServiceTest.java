package com.barrio.service;

import com.barrio.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioServiceTest {

    private final UsuarioService service = new UsuarioService();

    @Test
    void deberiaRegistrarUsuarioValido() {
        Usuario usuario = service.registrarUsuario("juanp", "1234", "ADMIN", "juan@example.com", "123456789");

        assertNotNull(usuario);
        assertTrue(usuario.getId() > 0);
        assertEquals("juanp", usuario.getIdentificador());
        assertEquals("1234", usuario.getClave());
        assertEquals("ADMIN", usuario.getPerfil());
        assertEquals("juan@example.com", usuario.getEmail());
        assertEquals("123456789", usuario.getTelefono());
    }

    @Test
    void deberiaLanzarErrorCuandoIdentificadorEsInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.registrarUsuario("", "1234", "USER", "user@example.com", "111222333"));
        assertEquals("Identificador debe tener 1-10 caracteres", ex.getMessage());
    }

    @Test
    void deberiaLanzarErrorCuandoClaveEsInvalida() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.registrarUsuario("pepito", "123", "USER", "pepito@example.com", "111222333"));
        assertEquals("Clave debe tener 4-8 caracteres", ex.getMessage());
    }

    @Test
    void deberiaLanzarErrorCuandoIdentificadorEsNull() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.registrarUsuario(null, "1234", "USER", "null@example.com", "111222333"));
        assertEquals("Identificador debe tener 1-10 caracteres", ex.getMessage());
    }

    @Test
    void deberiaLanzarErrorCuandoClaveEsNull() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.registrarUsuario("pepito", null, "USER", "null@example.com", "111222333"));
        assertEquals("Clave debe tener 4-8 caracteres", ex.getMessage());
    }

    @Test
    void deberiaRegistrarUsuarioConIdentificadorDeLongitudLimite() {
        Usuario usuarioMin = service.registrarUsuario("a", "1234", "USER", "a@example.com", "111222333");
        Usuario usuarioMax = service.registrarUsuario("abcdefjhij", "1234", "USER", "b@example.com", "111222333");

        assertEquals("a", usuarioMin.getIdentificador());
        assertEquals("abcdefjhij", usuarioMax.getIdentificador());
    }

    @Test
    void deberiaRegistrarUsuarioConClaveDeLongitudLimite() {
        Usuario claveMin = service.registrarUsuario("pepito", "1234", "USER", "c@example.com", "111222333");
        Usuario claveMax = service.registrarUsuario("pepito", "12345678", "USER", "d@example.com", "111222333");

        assertEquals("1234", claveMin.getClave());
        assertEquals("12345678", claveMax.getClave());
    }
}
