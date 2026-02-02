package com.informaticonfig.spring.comandero.co_mandero.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;
import jakarta.persistence.CascadeType;



@Entity
@Table(name = "mesas")
public class Mesa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMesa;

    private Integer terraza;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    @OneToMany(mappedBy = "mesa", cascade = CascadeType.ALL)
    private List<Pedido> pedidos;






    public Mesa(){};
    public Mesa(Integer mesa, Integer terraza, List<Pedido> pedidos){
        this.idMesa = mesa;
        this.terraza = terraza;
        this.pedidos = pedidos;
    }

    public int getId_Mesa(){
        return this.idMesa;
    }

    public int getTerraza(){
        return this.terraza;
    }
    public Estado getEstado(){
        return this.estado;
    }

    public void setIdMesa(int idMesa){
        this.idMesa = idMesa;
    }
    public void setTerraza(int terraza){
        this.terraza = terraza;
    }
    public void setEstado(Estado estado){
        this.estado = estado;
    }
}
