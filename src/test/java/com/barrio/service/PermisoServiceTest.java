package com.barrio.service;

import com.barrio.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PermisoServiceTest {

    private final PermisoService service = new PermisoService();

    @Test
    void deberiaPermitirAccesoCuandoEsVecinoYIdsCoinciden() {
        Usuario vecino = new Usuario();
        vecino.setPerfil("vecino");

        assertTrue(service.verificarAccesoVecino(vecino, 10L, 10L));
    }

    @Test
    void noDeberiaPermitirAccesoCuandoElPerfilNoEsVecino() {
        Usuario residente = new Usuario();
        residente.setPerfil("administrador");

        assertFalse(service.verificarAccesoVecino(residente, 10L, 10L));
    }

    @Test
    void noDeberiaPermitirAccesoCuandoIdsNoCoinciden() {
        Usuario vecino = new Usuario();
        vecino.setPerfil("vecino");

        assertFalse(service.verificarAccesoVecino(vecino, 10L, 11L));
    }

    @Test
    void noDeberiaPermitirAccesoCuandoUsuarioEsNull() {
        assertFalse(service.verificarAccesoVecino(null, 10L, 10L));
    }
}
