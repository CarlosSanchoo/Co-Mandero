package com.informaticonfig.spring.comandero.co_mandero.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;

@Entity
@Table (name = "familias")
public class Familia {
   
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private  Integer idFamilia;

    private String nombreFamilia;

    @ManyToOne
    private Familia familiaPadre;




    @OneToMany (mappedBy ="familia")
    private List<Producto> productos;

    @OneToMany (mappedBy = "familiaPadre")
    private List<Familia> subFamilias;





    public Familia(){}

    public Familia(int id, String nombre){
        this.idFamilia = id;
        this.nombreFamilia = nombre;
    }





    public int getIdFamilia(){
        return this.idFamilia;
    }
    public String getNombreFamilia(){
        return this.nombreFamilia;
    }
    public List<Producto> getProductos(){
        return this.productos;
    }
    public Familia getFamiliaPadre(){
        return this.familiaPadre;
    }
    public List<Familia> getSubFamilias(){
        return this.subFamilias;
    }


    public void setIdFamilia(int id){
        this.idFamilia = id;
    }
    public void setNombreFamilia (String nombre){
        this.nombreFamilia = nombre;
    }
    public void setProductos (List<Producto> productos){
        this.productos = productos;
    }
    public void setFamiliaPadre(Familia familia){
        this.familiaPadre = familia;
    }
    public void setSubFamilias(List<Familia> subFamilias){
        this.subFamilias = subFamilias;
    }


}
