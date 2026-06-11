package com.pragma.eventos.infrastructure;

import com.pragma.eventos.domain.Evento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService eventoService;

    @Autowired
    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping(produces = MediaType.APPLICATION_STREAM_JSON_VALUE)
    public Flux<Evento> getAllEventos() {
        return Flux.fromIterable(eventoService.getAllEventos());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Evento> saveEvento(@RequestBody Evento evento) {
        eventoService.saveEvento(evento);
        return Mono.just(evento);
    }
}