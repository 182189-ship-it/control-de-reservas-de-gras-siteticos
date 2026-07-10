package com.curso.canchas.service;

import com.curso.canchas.model.*;
import com.curso.canchas.repository.PagoRepository;
import com.curso.canchas.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio de pagos.
 *
 * TODO (Paso 13): Completa cada método.
 *                registrarPago es el más importante — lee el javadoc.
 */
@Service
@Transactional(readOnly = true)
public class PagoServiceImpl implements PagoService {

    private final PagoRepository pagoRepository;
    private final ReservaRepository reservaRepository;

    @Autowired
    public PagoServiceImpl(PagoRepository pagoRepository,
                            ReservaRepository reservaRepository) {
        this.pagoRepository = pagoRepository;
        this.reservaRepository = reservaRepository;
    }

    @Override
    public List<Pago> findAll() {
        // TODO
        return pagoRepository.findAll();
    }

    @Override
    public Optional<Pago> findById(Long id) {
        return pagoRepository.findById(id);
    }

    @Override
    public Optional<Pago> findByReservaId(Long reservaId) {
        return pagoRepository.findByReservaId(reservaId);
    }

    @Override
    @Transactional
    public Pago registrarPago(Long reservaId, String metodoPago) {
        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada con id: " + reservaId));

        Pago pago = new Pago(reserva, reserva.getTotalPrecio(), metodoPago);
        pago.setEstado(EstadoPago.PAGADO);
        pago.setFechaPago(LocalDateTime.now());

        reserva.setEstado(EstadoReserva.CONFIRMADA);
        reservaRepository.save(reserva);

        return pagoRepository.save(pago);
    }

    @Override
    @Transactional
    public void reembolsar(Long pagoId) {
        Pago pago = pagoRepository.findById(pagoId)
                .orElseThrow(() -> new IllegalArgumentException("Pago no encontrado con id: " + pagoId));
        pago.setEstado(EstadoPago.REEMBOLSADO);
        pagoRepository.save(pago);

        Reserva reserva = pago.getReserva();
        reserva.setEstado(EstadoReserva.CANCELADA);
        reservaRepository.save(reserva);
    }

    @Override
    public BigDecimal calcularIngresosTotales() {
        BigDecimal total = pagoRepository.calcularIngresosTotales();
        return total != null ? total : BigDecimal.ZERO;
    }

    @Override
    public long contarPagosPendientes() {
        return pagoRepository.countByEstado(EstadoPago.PENDIENTE);
    }
}
