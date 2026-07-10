package com.curso.canchas.service;

import com.curso.canchas.model.Pago;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Contrato de operaciones para la gestión de pagos.
 *
 * TODO (Paso 13): Crea PagoServiceImpl.
 *                registrarPago debe marcar la reserva como CONFIRMADA también.
 */
public interface PagoService {

    List<Pago> findAll();
    Optional<Pago> findById(Long id);
    Optional<Pago> findByReservaId(Long reservaId);

    Pago registrarPago(Long reservaId, String metodoPago);
    void reembolsar(Long pagoId);

    BigDecimal calcularIngresosTotales();
    long contarPagosPendientes();
}
