package com.curso.canchas.service;

import com.curso.canchas.model.EstadoReserva;
import com.curso.canchas.model.Reserva;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Contrato de operaciones para la gestión de reservas.
 *
 * TODO (Paso 12): Crea ReservaServiceImpl.
 *                Presta atención a crearReserva — debe calcular el totalPrecio
 *                y verificar que no exista traslape de horarios.
 */
public interface ReservaService {

    List<Reserva> findAll();
    Optional<Reserva> findById(Long id);
    List<Reserva> findByFecha(LocalDate fecha);
    List<Reserva> findByEstado(EstadoReserva estado);
    List<Reserva> findHoy();
    List<Reserva> buscarPorCliente(String nombre);

    Reserva crearReserva(Reserva reserva);
    void confirmar(Long id);
    void cancelar(Long id);
    void completar(Long id);
    void deleteById(Long id);

    long contarReservasHoy();
}
