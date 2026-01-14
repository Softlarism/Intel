package com.example.Softlarism.Service.impl;

import com.example.Softlarism.Model.Comunidad;
import com.example.Softlarism.Repository.ComunidadRepository;
import com.example.Softlarism.Service.ComunidadService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class ComunidadServiceImpl implements ComunidadService {
    private final ComunidadRepository comunidadRepository;

    @Override
    public List<Comunidad> getAll(){
        return comunidadRepository.findAll();
    }

    @Override
    public Comunidad getById(Integer id){
        return comunidadRepository.findById(id).orElse(null);
    }

    @Override
    public Comunidad save(Comunidad comunidad){
        return comunidadRepository.save(comunidad);
    }

    @Override
    public void delete(Integer id){
        comunidadRepository.deleteById(id);
    }

    @Override
    public Comunidad update(Integer id, Comunidad comunidad){
        Comunidad aux = comunidadRepository.getById( id );
        comunidad.setId_comunidad(comunidad.getId_comunidad());
        comunidad.setCnombre(comunidad.getCnombre());
        comunidad.setCp2(comunidad.getCp2());
        comunidadRepository.save(aux);
        return aux;
    }
}
