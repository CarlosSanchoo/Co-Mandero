package com.informaticonfig.spring.comandero.co_mandero.services;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.informaticonfig.spring.comandero.co_mandero.DTOs.FamiliaDTO;
import com.informaticonfig.spring.comandero.co_mandero.models.Familia;
import com.informaticonfig.spring.comandero.co_mandero.repositories.FamiliaRepository;

@Service
public class FamiliaService {
    private final FamiliaRepository familiaRepository;

    public FamiliaService(FamiliaRepository familiaRepository){
        this.familiaRepository = familiaRepository;
    }

    public List<Familia> obtenerTodasFamilias(){
        return familiaRepository.findAll();
    }

    public Familia crearFamilia (FamiliaDTO familiaDTO){
        Familia familiaNueva = new Familia();
        familiaNueva.setNombreFamilia(familiaDTO.getNombreFamilia());
        if (familiaDTO.getNombreFamiliaPadre() != null && !familiaDTO.getNombreFamiliaPadre().isEmpty()){
            Optional<Familia> familiaPadreOpt = familiaRepository.findByNombreFamilia(familiaDTO.getNombreFamiliaPadre());
            if (familiaPadreOpt.isPresent()){
                familiaNueva.setFamiliaPadre(familiaPadreOpt.get());
            }
            else{
                throw new IllegalArgumentException("No se encontró una familia padre con el nombre "+ familiaDTO.getNombreFamiliaPadre());
            }
        }
        return familiaRepository.save(familiaNueva);
    }
}
