package com.barrio.service;

import com.barrio.model.Usuario;
import java.util.Objects;

public class PermisoService {
    public boolean verificarAccesoVecino(Usuario vecino, Long idInmuebleSolicitado, Long idVecinoSolicitante) {
        if (vecino == null || !"vecino".equals(vecino.getPerfil())) return false;
        return Objects.equals(idInmuebleSolicitado, idVecinoSolicitante);
    }
}
