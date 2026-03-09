package com.foroHub.Api.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.foroHub.Api.Model.Usuario;
import com.foroHub.Api.Repository.UsuarioRepository;
import com.foroHub.Api.dto.DatosRegistroUsuario;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario registrarUsuario(DatosRegistroUsuario datos){

        String passwordEncriptada = passwordEncoder.encode(datos.contrasena());

        Usuario usuario = new Usuario();
        usuario.setNombre(datos.nombre());
        usuario.setCorreoElectronico(datos.correoElectronico());
        usuario.setContrasena(passwordEncriptada);

        return usuarioRepository.save(usuario);
    }
}
