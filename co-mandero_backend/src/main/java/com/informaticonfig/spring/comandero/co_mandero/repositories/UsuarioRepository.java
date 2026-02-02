package com.informaticonfig.spring.comandero.co_mandero.repositories;
import org.springframework.stereotype.Repository;
import com.informaticonfig.spring.comandero.co_mandero.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}

