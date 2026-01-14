package com.example.Softlarism.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EventosDto {
    private int id_evento;
    private String tipo;
    private String descripcion;
    private int id_usuario;

}
