package com.curso.canchas.dto;

import com.curso.canchas.model.EstadoCancha;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Body para POST /api/canchas/{id}/estado
 */
@Data
public class CambiarEstadoRequest {

    @NotNull(message = "El estado es obligatorio")
    private EstadoCancha estado;
}
