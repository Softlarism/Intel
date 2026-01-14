package com.example.Softlarism.Service.impl;

import com.example.Softlarism.Model.Eventos;
import com.example.Softlarism.Repository.EventosRepository;
import com.example.Softlarism.Service.EventosService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class EventosServiceImpl implements EventosService {
    private final EventosRepository eventosRepository;

    @Override
    public List<Eventos> getAll() {
        return eventosRepository.findAll();
    }
    @Override
    public Eventos getById(Integer id) {
        return eventosRepository.findById(id).orElse(null);
    }
    @Override
    public Eventos save(Eventos eventos) {
        return eventosRepository.save(eventos);
    }
    @Override
    public void delete(Integer id) {
        eventosRepository.deleteById(id);
    }
    @Override
    public Eventos update (Integer id, Eventos eventos) {
        Eventos aux = eventosRepository.getById(id);
        eventos.setTipo(eventos.getTipo());
        eventos.setDescripcion(eventos.getDescripcion());
        eventos.setId_usuario(eventos.getId_usuario());
        eventos.setId_evento(eventos.getId_evento());
        eventosRepository.save(aux);
        return aux;
    }

}
