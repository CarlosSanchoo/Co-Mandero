package com.informaticonfig.spring.comandero.co_mandero.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_Usuario;
    
    private String nombre;




    public Usuario(){}
    public Usuario (int id, String nombre){
        this.id_Usuario = id;
        this.nombre = nombre;
    }

    public int getId_Usuario(){
        return this.id_Usuario;
    }
    public String getNombre(){
        return this.nombre;
    }
    public void setId_Usuario(int id){
        this.id_Usuario = id;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

}
