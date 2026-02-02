package com.informaticonfig.spring.comandero.co_mandero.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.informaticonfig.spring.comandero.co_mandero.models.Mesa;
import com.informaticonfig.spring.comandero.co_mandero.repositories.MesaRepository;

@Service
public class MesaService {
    private final MesaRepository mesaRepository;

    public MesaService(MesaRepository mesaRepository) {
        this.mesaRepository = mesaRepository;
    }
    public List<Mesa> obtenerTodas() {
        List<Mesa> lista = mesaRepository.findAll();
        List<Mesa> invertida = new ArrayList<>();
        for (int i = lista.size()-1; i >=0; i--){
            invertida.add(lista.get(i));
        }
        return invertida;
    }

}
