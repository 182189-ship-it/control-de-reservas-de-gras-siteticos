package com.curso.canchas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Body para POST /api/pagos/registrar/{reservaId}
 */
@Data
public class RegistrarPagoRequest {

    @NotBlank(message = "El método de pago es obligatorio")
    private String metodoPago;
}
