package com.curso.canchas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Entidad que representa una Reserva de cancha.
 *
 * Una reserva vincula una Cancha con un cliente (nombre + teléfono)
 * para una fecha y rango de horas específico.
 *
 * TODO (Paso 4): Completa los métodos @PrePersist y @PreUpdate.
 *               ¿Qué otros métodos de ciclo de vida podría necesitar esta entidad?
 */
@Entity
@Table(name = "reservas")
@Data
@NoArgsConstructor
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- Relación con Cancha ---
    /**
     * TODO (Paso 5): Entiende @ManyToOne y @JoinColumn.
     *               ¿Qué columna se crea en la tabla reservas?
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cancha_id", nullable = false)
    private Cancha cancha;

    // --- Datos del cliente ---
    @NotBlank(message = "El nombre del cliente es obligatorio")
    @Size(max = 100)
    @Column(name = "nombre_cliente", nullable = false, length = 100)
    private String nombreCliente;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(max = 20)
    @Column(name = "telefono_cliente", nullable = false, length = 20)
    private String telefonoCliente;

    // --- Fecha y hora ---
    @NotNull(message = "La fecha es obligatoria")
    @Column(nullable = false)
    private LocalDate fecha;

    @NotNull(message = "La hora de inicio es obligatoria")
    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;

    @NotNull(message = "La hora de fin es obligatoria")
    @Column(name = "hora_fin", nullable = false)
    private LocalTime horaFin;

    // --- Precio calculado al momento de la reserva ---
    /**
     * Se guarda el precio total para que no cambie aunque cambie el precio de la cancha.
     *
     * TODO (Paso 6): ¿Cómo calcularías el totalPrecio?
     *               Pista: horas entre horaInicio y horaFin × cancha.precioHora
     */
    @Column(name = "total_precio", precision = 8, scale = 2)
    private BigDecimal totalPrecio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoReserva estado = EstadoReserva.PENDIENTE;

    @Column(length = 300)
    private String notas;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // TODO (Paso 4): Completa estos métodos
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Reserva(Cancha cancha, String nombreCliente, String telefonoCliente,
                   LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        this.cancha = cancha;
        this.nombreCliente = nombreCliente;
        this.telefonoCliente = telefonoCliente;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }
}
