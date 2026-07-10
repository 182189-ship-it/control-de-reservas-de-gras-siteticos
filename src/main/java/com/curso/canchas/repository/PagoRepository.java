package com.curso.canchas.repository;

import com.curso.canchas.model.EstadoPago;
import com.curso.canchas.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para la entidad Pago.
 *
 * TODO (Paso 10): Analiza la query de ingresosTotales.
 *                ¿Qué devuelve si no hay pagos? ¿Cómo manejarías ese caso en el servicio?
 */
@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {

    // Busca el pago de una reserva específica
    Optional<Pago> findByReservaId(Long reservaId);

    // Pagos por estado
    List<Pago> findByEstado(EstadoPago estado);

    // Pagos por método de pago
    List<Pago> findByMetodoPago(String metodoPago);

    // Pagos en un rango de fechas
    List<Pago> findByFechaPagoBetween(LocalDateTime desde, LocalDateTime hasta);

    /**
     * Suma total de ingresos de pagos en estado PAGADO.
     * Devuelve null si no hay registros — maneja ese caso en el servicio.
     *
     * TODO (Desafío): Modifica esta query para filtrar por rango de fechas.
     */
    @Query("SELECT SUM(p.monto) FROM Pago p WHERE p.estado = 'PAGADO'")
    BigDecimal calcularIngresosTotales();

    long countByEstado(EstadoPago estado);
}
