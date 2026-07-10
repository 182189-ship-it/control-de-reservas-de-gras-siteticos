package com.curso.canchas.service;

import com.curso.canchas.model.Cancha;
import com.curso.canchas.model.EstadoCancha;
import com.curso.canchas.repository.CanchaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio de canchas.
 *
 * TODO (Paso 11): Completa cada método usando el repositorio inyectado.
 */
@Service
@Transactional(readOnly = true)
public class CanchaServiceImpl implements CanchaService {

    private final CanchaRepository canchaRepository;

    @Autowired
    public CanchaServiceImpl(CanchaRepository canchaRepository) {
        this.canchaRepository = canchaRepository;
    }

    @Override
    public List<Cancha> findAll() {
        // TODO: Devuelve todas las canchas
        return canchaRepository.findAll();
    }

    @Override
    public Optional<Cancha> findById(Long id) {
        return canchaRepository.findById(id);
    }

    @Override
    public List<Cancha> findByEstado(EstadoCancha estado) {
        return canchaRepository.findByEstado(estado);
    }

    @Override
    public List<Cancha> findDisponibles(LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        return canchaRepository.findDisponiblesEnHorario(fecha, horaInicio, horaFin);
    }

    @Override
    public List<Cancha> buscarPorNombre(String nombre) {
        return canchaRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    @Transactional
    public Cancha save(Cancha cancha) {
        return canchaRepository.save(cancha);
    }

    @Override
    @Transactional
    public Cancha update(Long id, Cancha datos) {
        Cancha cancha = canchaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cancha no encontrada con id: " + id));
        cancha.setNombre(datos.getNombre());
        cancha.setDescripcion(datos.getDescripcion());
        cancha.setTamanio(datos.getTamanio());
        cancha.setPrecioHora(datos.getPrecioHora());
        return canchaRepository.save(cancha);
    }

    @Override
    @Transactional
    public void cambiarEstado(Long id, EstadoCancha nuevoEstado) {
        Cancha cancha = canchaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cancha no encontrada con id: " + id));
        cancha.setEstado(nuevoEstado);
        canchaRepository.save(cancha);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        canchaRepository.deleteById(id);
    }

    @Override
    public long contarDisponibles() {
        return canchaRepository.countByEstado(EstadoCancha.DISPONIBLE);
    }
}
