package com.informaticonfig.spring.comandero.co_mandero.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.informaticonfig.spring.comandero.co_mandero.repositories.FamiliaRepository;
import com.informaticonfig.spring.comandero.co_mandero.repositories.ProductoRepository;
import com.informaticonfig.spring.comandero.co_mandero.models.Familia;
import com.informaticonfig.spring.comandero.co_mandero.models.Producto;
import com.informaticonfig.spring.comandero.co_mandero.DTOs.ProductoDTO;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final FamiliaRepository familiaRepository;

    public ProductoService(ProductoRepository productoRepository, FamiliaRepository familiaRepository){
        this.productoRepository = productoRepository;
        this.familiaRepository = familiaRepository;
    }

    public Producto crearProducto(ProductoDTO productoDTO){
        Producto producto = new Producto();
        producto.setNombre(productoDTO.getNombre());
        producto.setPrecio(productoDTO.getPrecio());
        Optional<Familia> fam = familiaRepository.findByNombreFamilia(productoDTO.getNombreFamilia());
        producto.setFamilia(fam.get());
        return productoRepository.save(producto);
    }
}
