package com.foroHub.Api.Controller;

import com.foroHub.Api.Service.TokenService;
import com.foroHub.Api.dto.DatosAutenticacionUsuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private final AuthenticationManager authenticationManager;

    @Autowired
    private final TokenService tokenService;

    public AutenticacionController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping
    public ResponseEntity autenticar(@RequestBody DatosAutenticacionUsuario datos){

        var authenticationToken =
                new UsernamePasswordAuthenticationToken(datos.usuario(), datos.contrasena());
        System.out.println("Autenticando usuario: " + datos.usuario() + " con contraseña: " + datos.contrasena());
        
        var authentication = authenticationManager.authenticate(authenticationToken);
        System.out.println(authentication.isAuthenticated() ? "Autenticación exitosa" : "Autenticación fallida");

        var token = tokenService.generarToken(datos.usuario());
        System.out.println("Token generado: " + token);

        return ResponseEntity.ok(token);
    }
}
