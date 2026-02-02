package com.informaticonfig.spring.comandero.co_mandero.DTOs;

public class UsuarioDTO {
    private String nombre;

    public UsuarioDTO() {}

    public UsuarioDTO(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}

