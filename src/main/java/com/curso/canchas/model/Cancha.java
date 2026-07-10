package com.curso.canchas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * Entidad que representa una Cancha Sintética.
 *
 * TODO (Paso 2): Revisa los campos y verifica que coincidan
 *               con los requisitos del negocio.
 *               ¿Falta algún atributo importante?
 */
@Entity
@Table(name = "canchas")
@Data
@NoArgsConstructor
public class Cancha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 80, message = "El nombre no puede superar los 80 caracteres")
    @Column(nullable = false, length = 80)
    private String nombre;

    @Size(max = 300)
    @Column(length = 300)
    private String descripcion;

    /**
     * Tamaño de la cancha: "5v5", "7v7", "11v11", etc.
     * TODO: ¿Convertirías esto a un Enum? ¿Por qué sí o no?
     */
    @NotBlank(message = "El tamaño es obligatorio")
    @Column(nullable = false, length = 20)
    private String tamanio;

    /**
     * Precio por hora de alquiler.
     * Se usa BigDecimal para evitar errores de precisión con dinero.
     */
    @NotNull(message = "El precio por hora es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    @Column(name = "precio_hora", nullable = false, precision = 8, scale = 2)
    private BigDecimal precioHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoCancha estado = EstadoCancha.DISPONIBLE;

    /**
     * Relación: una cancha tiene muchas reservas.
     * mappedBy indica que Reserva es el dueño de la relación.
     *
     * TODO (Paso 3): Entiende qué hace cascade y orphanRemoval.
     *               ¿Qué pasaría si eliminas una cancha con reservas activas?
     */
    @OneToMany(mappedBy = "cancha", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reserva> reservas;

    public Cancha(String nombre, String descripcion, String tamanio, BigDecimal precioHora) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tamanio = tamanio;
        this.precioHora = precioHora;
    }
}
