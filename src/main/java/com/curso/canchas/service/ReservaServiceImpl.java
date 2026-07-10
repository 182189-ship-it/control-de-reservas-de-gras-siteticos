package com.curso.canchas.service;

import com.curso.canchas.model.*;
import com.curso.canchas.repository.CanchaRepository;
import com.curso.canchas.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio de reservas.
 *
 * TODO (Paso 12): Completa cada método.
 *                Presta especial atención a crearReserva — es el más complejo.
 */
@Service
@Transactional(readOnly = true)
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository reservaRepository;
    private final CanchaRepository canchaRepository;

    @Autowired
    public ReservaServiceImpl(ReservaRepository reservaRepository,
                               CanchaRepository canchaRepository) {
        this.reservaRepository = reservaRepository;
        this.canchaRepository = canchaRepository;
    }

    @Override
    public List<Reserva> findAll() {
        // TODO: Devuelve todas las reservas
        return reservaRepository.findAll();
    }

    @Override
    public Optional<Reserva> findById(Long id) {
        return reservaRepository.findById(id);
    }

    @Override
    public List<Reserva> findByFecha(LocalDate fecha) {
        return reservaRepository.findByFecha(fecha);
    }

    @Override
    public List<Reserva> findByEstado(EstadoReserva estado) {
        return reservaRepository.findByEstado(estado);
    }

    @Override
    public List<Reserva> findHoy() {
        return reservaRepository.findByFechaOrderByHoraInicio(LocalDate.now());
    }

    @Override
    public List<Reserva> buscarPorCliente(String nombre) {
        return reservaRepository.findByNombreClienteContainingIgnoreCase(nombre);
    }

    @Override
    @Transactional
    public Reserva crearReserva(Reserva reserva) {
        if (reserva.getCancha() == null || reserva.getCancha().getId() == null) {
            throw new IllegalArgumentException("Debe seleccionar una cancha");
        }

        Cancha cancha = canchaRepository.findById(reserva.getCancha().getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cancha no encontrada con id: " + reserva.getCancha().getId()));
        reserva.setCancha(cancha);

        if (!reserva.getHoraFin().isAfter(reserva.getHoraInicio())) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la de inicio");
        }

        long horas = ChronoUnit.HOURS.between(reserva.getHoraInicio(), reserva.getHoraFin());
        BigDecimal total = cancha.getPrecioHora().multiply(BigDecimal.valueOf(horas));
        reserva.setTotalPrecio(total);

        return reservaRepository.save(reserva);
    }

    @Override
    @Transactional
    public void confirmar(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada con id: " + id));
        reserva.setEstado(EstadoReserva.CONFIRMADA);
        reservaRepository.save(reserva);
    }

    @Override
    @Transactional
    public void cancelar(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada con id: " + id));
        reserva.setEstado(EstadoReserva.CANCELADA);
        reservaRepository.save(reserva);
    }

    @Override
    @Transactional
    public void completar(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada con id: " + id));
        reserva.setEstado(EstadoReserva.COMPLETADA);
        reservaRepository.save(reserva);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        reservaRepository.deleteById(id);
    }

    @Override
    public long contarReservasHoy() {
        return reservaRepository.countByFechaAndEstado(LocalDate.now(), EstadoReserva.CONFIRMADA);
    }
}
