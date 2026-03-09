package com.foroHub.Api.dto;

import jakarta.validation.constraints.NotBlank;

public record DatosActualizarTopico (

    String titulo,
    String mensaje,
    String status
){
    
}
