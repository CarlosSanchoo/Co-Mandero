package com.informaticonfig.spring.comandero.co_mandero.models;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPedido;

    private Integer cantidad;

    @ManyToOne
    @JoinColumn(name = "idMesa") 
    private Mesa mesa;

    @ManyToOne
    @JoinColumn(name = "idProducto")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    private LocalDateTime fechaHora;

    @Enumerated (EnumType.STRING)
    private Estado estado;








    

    // Getters
    public Integer getIdPedido() {
        return idPedido;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public Producto getProducto() {
        return producto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public Estado getEstado() {
        return estado;
    }

    // Setters
    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
