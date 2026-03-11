package com.forohub.controller;

import com.forohub.domain.usuario.Usuario;
import com.forohub.dto.DatosAutenticacionUsuario;
import com.forohub.dto.DatosJWTToken;
import com.forohub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public DatosJWTToken autenticar(@RequestBody @Valid DatosAutenticacionUsuario datos) {
        Authentication authToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.clave());
        var autenticacion = manager.authenticate(authToken);
        var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());
        return new DatosJWTToken(tokenJWT);
    }
}
