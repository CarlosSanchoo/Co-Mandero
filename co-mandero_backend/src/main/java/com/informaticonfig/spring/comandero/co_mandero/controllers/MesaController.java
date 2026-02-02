package com.informaticonfig.spring.comandero.co_mandero.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.comandero.co_mandero.models.Mesa;
import com.informaticonfig.spring.comandero.co_mandero.services.MesaService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class MesaController {
    
    private final MesaService mesaService;

    public MesaController (MesaService mesaService){
        this.mesaService = mesaService;
    }

    @GetMapping("/mesas")
    public List<Mesa> obtenerMesas() {
        return mesaService.obtenerTodas();
    }
}
