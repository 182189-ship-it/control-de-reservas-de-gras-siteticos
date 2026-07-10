package com.curso.canchas.repository;

import com.curso.canchas.model.Cancha;
import com.curso.canchas.model.EstadoCancha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Repositorio JPA para la entidad Cancha.
 *
 * TODO (Paso 8): Lee cada método y entiende qué hace.
 *               Spring Data JPA genera la SQL automáticamente a partir del nombre.
 *               Prueba en la consola H2: http://localhost:8080/h2-console
 */
@Repository
public interface CanchaRepository extends JpaRepository<Cancha, Long> {

    // Canchas por estado (DISPONIBLE, OCUPADA, EN_MANTENIMIENTO)
    List<Cancha> findByEstado(EstadoCancha estado);

    // Canchas por tamaño ("5v5", "7v7", etc.)
    List<Cancha> findByTamanio(String tamanio);

    // Busca por nombre (sin distinguir mayúsculas)
    List<Cancha> findByNombreContainingIgnoreCase(String nombre);

    /**
     * TODO (Desafío): Esta query devuelve canchas que NO tienen reservas
     *                 confirmadas en la fecha y rango horario pedido.
     *                 Analiza el JPQL y explica en clase cómo funciona el NOT EXISTS.
     */
    @Query("""
        SELECT c FROM Cancha c
        WHERE c.estado = 'DISPONIBLE'
          AND NOT EXISTS (
              SELECT r FROM Reserva r
              WHERE r.cancha = c
                AND r.fecha = :fecha
                AND r.estado IN ('PENDIENTE', 'CONFIRMADA')
                AND r.horaInicio < :horaFin
                AND r.horaFin > :horaInicio
          )
        """)
    List<Cancha> findDisponiblesEnHorario(LocalDate fecha, LocalTime horaInicio, LocalTime horaFin);

    long countByEstado(EstadoCancha estado);
}
