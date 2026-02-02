package com.informaticonfig.spring.comandero.co_mandero.repositories;

import com.informaticonfig.spring.comandero.co_mandero.models.Producto;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer>{
}
