package com.informaticonfig.spring.comandero.co_mandero.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.comandero.co_mandero.DTOs.UsuarioDTO;
import com.informaticonfig.spring.comandero.co_mandero.models.Usuario;
import com.informaticonfig.spring.comandero.co_mandero.services.UsuarioService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController (UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }


    @PostMapping("/envioNombre")
    public Usuario guardarNombre(@RequestBody UsuarioDTO dto) {
        return usuarioService.crearUsuario(dto);
    }

    @GetMapping("/usuarios")
    public List<Usuario> obtenerUsuarios() {
        return usuarioService.obtenerTodos();
    }
}
