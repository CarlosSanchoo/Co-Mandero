package com.informaticonfig.spring.comandero.co_mandero.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.comandero.co_mandero.services.ProductoService;
import com.informaticonfig.spring.comandero.co_mandero.models.Producto;
import com.informaticonfig.spring.comandero.co_mandero.DTOs.ProductoDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService){
        this.productoService = productoService;
    }

    @PostMapping("/insertarProducto")
    public Producto setProducto(@RequestBody ProductoDTO producto) {
        return productoService.crearProducto(producto);
    }
    
}
