package com.informaticonfig.spring.comandero.co_mandero.DTOs;

public class FamiliaDTO {
    private String nombreFamilia;
    private String nombreFamiliaPadre;


    public FamiliaDTO (){};
    public FamiliaDTO (String nombreFamilia, String nombreFamiliaPadre){
        this.nombreFamilia = nombreFamilia;
        this.nombreFamiliaPadre = nombreFamiliaPadre;
    }

    //getters
    public String getNombreFamilia(){
        return this.nombreFamilia;
    }
    public String getNombreFamiliaPadre(){
        return nombreFamiliaPadre;
    }


    //setters
    public void setNombreFamilia(String nombre){
        this.nombreFamilia = nombre;
    }
    public void setNombreFamiliaPadre(String nombrePadre){
        this.nombreFamiliaPadre = nombrePadre;
    }

}
