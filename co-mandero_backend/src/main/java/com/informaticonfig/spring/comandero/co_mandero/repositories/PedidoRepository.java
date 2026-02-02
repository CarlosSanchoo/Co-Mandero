package com.informaticonfig.spring.comandero.co_mandero.repositories;
import com.informaticonfig.spring.comandero.co_mandero.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}