package com.informaticonfig.spring.comandero.co_mandero.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;



@Entity
@Table(name = "productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto;

    private String nombre;

    private Float precio;

    @ManyToOne
    private Familia familia;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL)
    private List<Pedido> pedidos;




    public Producto(){}
    public Producto(int id, String nombre, float precio, Familia familia){
        this.idProducto = id;
        this.nombre = nombre;
        this.precio = precio;
        this.familia = familia;
    }

    public int getIdProducto(){
        return this.idProducto;
    }
    public String getNombre(){
        return this.nombre;
    }
    public float getPrecio(){
        return this.precio;
    }
    public List<Pedido> getPedidos(){
        return this.pedidos;
    }
    public Familia getFamilia(){
        return this.familia;
    }



    public void setIdProducto(int id){
        this.idProducto = id;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setPrecio(float precio){
        this.precio = precio;
    }
    public void setFamilia (Familia familia){
        this.familia = familia;
    }
}
