package com.pragma.eventos.infrastructure;

import com.pragma.eventos.domain.Evento;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {
    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    public List<Evento> getAllEventos() {
        return eventoRepository.findAll();
    }

    public void saveEvento(Evento evento) {
        eventoRepository.save(evento);
    }
}