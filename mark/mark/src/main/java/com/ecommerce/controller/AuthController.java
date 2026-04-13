package com.ecommerce.controller;

import com.ecommerce.model.Usuario;
import com.ecommerce.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/login")
    public Usuario login(@RequestBody Usuario u) {
        return service.login(u.getUsername(), u.getPassword());
    }

    @PostMapping("/register")
    public Usuario register(@RequestBody Usuario u) {
        return service.registrar(u);
    }
}