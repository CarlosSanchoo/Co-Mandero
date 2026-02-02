package com.informaticonfig.spring.comandero.co_mandero.DTOs;


public class PedidoDTO {
    private int cantidad;   
    private int idMesa;
    private int idProducto;
    private int idUsuario;

    public PedidoDTO(int cantidad, int idMesa, int idProducto, int idUsuario){
        this.cantidad = cantidad;
        this.idMesa = idMesa;
        this.idProducto = idProducto;
        this.idUsuario = idUsuario;
    }

    // Getters
    public int getCantidad() {
        return cantidad;
    }

    public int getIdMesa() {
        return idMesa;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    // Setters
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setIdMesa(int idMesa) {
        this.idMesa = idMesa;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
}
