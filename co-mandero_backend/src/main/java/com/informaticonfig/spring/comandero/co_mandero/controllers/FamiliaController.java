package com.informaticonfig.spring.comandero.co_mandero.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.comandero.co_mandero.DTOs.FamiliaDTO;
import com.informaticonfig.spring.comandero.co_mandero.models.Familia;
import com.informaticonfig.spring.comandero.co_mandero.services.FamiliaService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class FamiliaController {
    
    private final FamiliaService familiaService;

    public FamiliaController (FamiliaService familiaService){
        this.familiaService = familiaService;
    }


    @GetMapping("/familias")
    public List<Familia> obtenerFamilias() {
        return familiaService.obtenerTodasFamilias();
    }
    
    @PostMapping("/crearFamilia")
    public Familia guardarFamilia(@RequestBody FamiliaDTO familiaDTO) {
        System.out.println(familiaDTO.getNombreFamilia() + " " + familiaDTO.getNombreFamiliaPadre());
        return familiaService.crearFamilia(familiaDTO);
    }
}
