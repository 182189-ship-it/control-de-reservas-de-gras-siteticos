package com.curso.canchas.dto;

import com.curso.canchas.model.EstadoPago;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de Pago para la API REST (solo lectura; el registro de pago
 * se hace vía RegistrarPagoRequest).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagoDTO {

    private Long id;
    private Long reservaId;
    private String clienteNombre;
    private BigDecimal monto;
    private String metodoPago;
    private EstadoPago estado;
    private LocalDateTime fechaPago;
    private String observaciones;
    private LocalDateTime createdAt;
}
