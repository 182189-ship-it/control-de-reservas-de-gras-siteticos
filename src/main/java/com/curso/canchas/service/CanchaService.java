package com.curso.canchas.service;

import com.curso.canchas.model.Cancha;
import com.curso.canchas.model.EstadoCancha;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

/**
 * Contrato de operaciones para la gestión de canchas.
 *
 * TODO (Paso 11): Crea CanchaServiceImpl que implemente esta interfaz.
 *                Inyecta CanchaRepository y delega cada operación.
 */
public interface CanchaService {

    List<Cancha> findAll();
    Optional<Cancha> findById(Long id);
    List<Cancha> findByEstado(EstadoCancha estado);
    List<Cancha> findDisponibles(LocalDate fecha, LocalTime horaInicio, LocalTime horaFin);
    List<Cancha> buscarPorNombre(String nombre);

    Cancha save(Cancha cancha);
    Cancha update(Long id, Cancha datos);
    void cambiarEstado(Long id, EstadoCancha nuevoEstado);
    void deleteById(Long id);

    long contarDisponibles();
}
