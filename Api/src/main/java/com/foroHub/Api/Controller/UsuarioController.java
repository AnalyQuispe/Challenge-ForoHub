package com.foroHub.Api.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import com.foroHub.Api.Service.UsuarioService;
import com.foroHub.Api.dto.DatosRegistroUsuario;


@RestController
@RequestMapping("/registrar")

public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public void registrar(@RequestBody DatosRegistroUsuario datos){
        usuarioService.registrarUsuario(datos);
    }
}
