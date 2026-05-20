package com.barrio.service;

import com.barrio.model.Usuario;

public class UsuarioService {
    public Usuario registrarUsuario(String identificador, String clave, String perfil, String email, String telefono) {
        if (identificador == null || identificador.length() < 1 || identificador.length() > 10)
            throw new IllegalArgumentException("Identificador debe tener 1-10 caracteres");
        if (clave == null || clave.length() < 4 || clave.length() > 8)
            throw new IllegalArgumentException("Clave debe tener 4-8 caracteres");
        Usuario u = new Usuario();
        u.setId(System.currentTimeMillis());
        u.setIdentificador(identificador);
        u.setClave(clave);
        u.setPerfil(perfil);
        u.setEmail(email);
        u.setTelefono(telefono);
        return u;
    }
}
