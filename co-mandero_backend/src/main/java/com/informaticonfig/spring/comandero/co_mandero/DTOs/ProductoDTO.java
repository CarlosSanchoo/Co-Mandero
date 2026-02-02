package com.informaticonfig.spring.comandero.co_mandero.DTOs;


public class ProductoDTO {
    private String nombre;
    private Float precio;
    private String nombreFamilia;

    public ProductoDTO(){}
    public ProductoDTO(String nombre, float precio, String nombreFamilia){
        this.nombre = nombre;
        this.precio = precio;
        this.nombreFamilia = nombreFamilia;
    }
    public String getNombreFamilia(){
        return this.nombreFamilia;
    }
    public String getNombre(){
        return this.nombre;
    }
    public float getPrecio(){
        return this.precio;
    }

    public void setNombreFamilia(String n){
        this.nombreFamilia = n;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setPrecio (float precio){
        this.precio = precio;
    }

}
