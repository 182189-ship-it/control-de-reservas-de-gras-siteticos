package com.curso.canchas.dto;

import com.curso.canchas.model.EstadoReserva;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * DTO de Reserva para la API REST.
 * En creación solo se necesita canchaId; en respuesta se incluyen datos
 * de la cancha aplanados para que el cliente (Angular) no tenga que hacer otra llamada.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservaDTO {

    private Long id;

    @NotNull(message = "El id de la cancha es obligatorio")
    private Long canchaId;

    // Solo se llenan en la respuesta (informativo)
    private String canchaNombre;

    @NotBlank(message = "El nombre del cliente es obligatorio")
    @Size(max = 100)
    private String nombreCliente;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(max = 20)
    private String telefonoCliente;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "La hora de inicio es obligatoria")
    private LocalTime horaInicio;

    @NotNull(message = "La hora de fin es obligatoria")
    private LocalTime horaFin;

    private BigDecimal totalPrecio;

    private EstadoReserva estado;

    private String notas;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
