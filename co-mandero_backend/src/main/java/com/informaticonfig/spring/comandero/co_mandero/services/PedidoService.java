package com.informaticonfig.spring.comandero.co_mandero.services;

import java.time.LocalDateTime;
import com.informaticonfig.spring.comandero.co_mandero.DTOs.PedidoDTO;
import org.springframework.stereotype.Service;

import com.informaticonfig.spring.comandero.co_mandero.models.Estado;
import com.informaticonfig.spring.comandero.co_mandero.models.Pedido;
import com.informaticonfig.spring.comandero.co_mandero.models.Usuario;
import com.informaticonfig.spring.comandero.co_mandero.models.Mesa;
import com.informaticonfig.spring.comandero.co_mandero.models.Producto;
import com.informaticonfig.spring.comandero.co_mandero.repositories.MesaRepository;
import com.informaticonfig.spring.comandero.co_mandero.repositories.PedidoRepository;
import com.informaticonfig.spring.comandero.co_mandero.repositories.ProductoRepository;
import com.informaticonfig.spring.comandero.co_mandero.repositories.UsuarioRepository;

@Service
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public PedidoService (PedidoRepository pedidoRepository, MesaRepository mesaRepository, ProductoRepository productoRepository, UsuarioRepository usuarioRepository){
        this.pedidoRepository = pedidoRepository;
        this.mesaRepository = mesaRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public void crearPedido (PedidoDTO pedidoDTO){
            Pedido pedido = new Pedido();
            int cant = pedidoDTO.getCantidad();
            if (cant <= 0) throw new RuntimeException("Cantidad debe ser superior a 0");
            pedido.setCantidad(cant);
            Mesa mesa = mesaRepository.findById(pedidoDTO.getIdMesa())
            .orElseThrow(()->new RuntimeException("Mesa no encontrada"));
            pedido.setMesa(mesa);
            Producto producto = productoRepository.findById(pedidoDTO.getIdProducto())
            .orElseThrow(()->new RuntimeException("Producto no encontrado"));
            pedido.setProducto(producto);
            Usuario usuario = usuarioRepository.findById(pedidoDTO.getIdUsuario())
            .orElseThrow(()->new RuntimeException("Usuario no encontrado"));
            pedido.setUsuario(usuario);
            pedido.setFechaHora(LocalDateTime.now());
            pedido.setEstado(Estado.PENDIENTE);
            this.pedidoRepository.save(pedido);
    }
}
