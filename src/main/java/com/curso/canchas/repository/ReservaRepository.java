package com.curso.canchas.repository;

import com.curso.canchas.model.EstadoReserva;
import com.curso.canchas.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repositorio JPA para la entidad Reserva.
 *
 * TODO (Paso 9): Verifica que los nombres de los métodos sean correctos.
 *               Si el nombre no coincide con los campos de la entidad,
 *               Spring lanzará un error al arrancar.
 */
@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // Todas las reservas de una cancha específica
    List<Reserva> findByCanchaId(Long canchaId);

    // Reservas por fecha
    List<Reserva> findByFecha(LocalDate fecha);

    // Reservas por estado
    List<Reserva> findByEstado(EstadoReserva estado);

    // Reservas de hoy
    List<Reserva> findByFechaOrderByHoraInicio(LocalDate fecha);

    // Reservas de una cancha en una fecha específica
    List<Reserva> findByCanchaIdAndFechaOrderByHoraInicio(Long canchaId, LocalDate fecha);

    // Busca por nombre de cliente (parcial, sin case)
    List<Reserva> findByNombreClienteContainingIgnoreCase(String nombre);

    // Reservas de hoy pendientes o confirmadas (para mostrar disponibilidad)
    @Query("""
        SELECT r FROM Reserva r
        WHERE r.fecha = :fecha
          AND r.estado IN ('PENDIENTE', 'CONFIRMADA')
        ORDER BY r.horaInicio
        """)
    List<Reserva> findActivasPorFecha(LocalDate fecha);

    // Conteo de reservas confirmadas de hoy
    long countByFechaAndEstado(LocalDate fecha, EstadoReserva estado);
}
