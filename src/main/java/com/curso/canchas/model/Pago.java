package com.curso.canchas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que representa el Pago de una Reserva.
 *
 * Relación: una reserva tiene un único pago (OneToOne).
 *
 * TODO (Paso 7): Entiende la diferencia entre @OneToOne y @ManyToOne.
 *               ¿Por qué aquí usamos @OneToOne?
 */
@Entity
@Table(name = "pagos")
@Data
@NoArgsConstructor
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Relación 1:1 con Reserva.
     * La columna "reserva_id" vive en la tabla "pagos".
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reserva_id", nullable = false, unique = true)
    private Reserva reserva;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto debe ser mayor a 0")
    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal monto;

    /**
     * Método de pago: "EFECTIVO", "TRANSFERENCIA", "YAPE", "PLIN", etc.
     * TODO: ¿Lo convertirías a un Enum? Justifica tu respuesta en clase.
     */
    @NotBlank(message = "El método de pago es obligatorio")
    @Column(name = "metodo_pago", nullable = false, length = 30)
    private String metodoPago;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPago estado = EstadoPago.PENDIENTE;

    @Column(name = "fecha_pago")
    private LocalDateTime fechaPago;

    @Column(length = 200)
    private String observaciones;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Pago(Reserva reserva, BigDecimal monto, String metodoPago) {
        this.reserva = reserva;
        this.monto = monto;
        this.metodoPago = metodoPago;
    }
}
