package com.pragma.eventos.infrastructure;

import com.pragma.eventos.domain.Evento;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EventoRepository {
    private List<Evento> eventos = new ArrayList<>();

    public List<Evento> findAll() {
        return eventos;
    }

    public void save(Evento evento) {
        eventos.add(evento);
    }
}