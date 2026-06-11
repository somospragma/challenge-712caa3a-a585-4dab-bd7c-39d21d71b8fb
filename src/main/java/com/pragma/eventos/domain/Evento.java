package com.pragma.eventos.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evento {
    private String id;
    private String tipo;
    private String origen;
    private String descripcion;
}