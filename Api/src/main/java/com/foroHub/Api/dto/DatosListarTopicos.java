package com.foroHub.Api.dto;

import java.time.LocalDateTime;
import com.foroHub.Api.Model.Topico;

public record DatosListarTopicos (
    
    String titulo,
    String mensaje,
    LocalDateTime fechaCreacion,
    String status,
    String autorNombre,
    String cursoNombre
){

    public DatosListarTopicos (Topico topico) {
        this(
            topico.getTitulo(),
            topico.getMensaje(),
            topico.getFechaCreacion(),
            topico.getStatus(),
            topico.getAutor().getNombre(),
            topico.getCurso().getNombre());
    }
    
}
