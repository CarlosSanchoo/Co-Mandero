package com.informaticonfig.spring.comandero.co_mandero.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;


import org.springframework.web.bind.annotation.GetMapping;







@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class ComandaController {


    public ComandaController() {
    }

    @GetMapping("/mensaje")
    public String enviarMensaje() {
        return "Hola desde el Backend";
    }
 
    
    
}
