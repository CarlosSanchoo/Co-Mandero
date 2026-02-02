package com.informaticonfig.spring.comandero.co_mandero.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.comandero.co_mandero.services.PedidoService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class PedidoController {
    

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService){
        this.pedidoService = pedidoService;
    }
    
}
