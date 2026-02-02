package com.informaticonfig.spring.comandero.co_mandero.repositories;
import com.informaticonfig.spring.comandero.co_mandero.models.Familia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface FamiliaRepository extends JpaRepository<Familia, Integer>{
    Optional<Familia> findByNombreFamilia(String nombre);
}