package com.curso.canchas.dto;

import com.curso.canchas.model.EstadoCancha;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO usado tanto para crear/actualizar (request) como para devolver (response)
 * una Cancha vía la API REST. Evita exponer la lista de reservas (recursión JSON).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CanchaDTO {

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 80, message = "El nombre no puede superar los 80 caracteres")
    private String nombre;

    @Size(max = 300)
    private String descripcion;

    @NotBlank(message = "El tamaño es obligatorio")
    private String tamanio;

    @NotNull(message = "El precio por hora es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private BigDecimal precioHora;

    private EstadoCancha estado;
}
