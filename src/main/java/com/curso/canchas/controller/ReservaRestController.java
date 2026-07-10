package com.curso.canchas.controller;

import com.curso.canchas.dto.ReservaDTO;
import com.curso.canchas.model.Cancha;
import com.curso.canchas.model.EstadoReserva;
import com.curso.canchas.model.Reserva;
import com.curso.canchas.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

/**
 * API REST de Reservas — base path: /api/reservas
 */
@RestController
@RequestMapping("/api/reservas")
public class ReservaRestController {

    private final ReservaService reservaService;

    @Autowired
    public ReservaRestController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    /** GET /api/reservas?fecha=YYYY-MM-DD&estado=CONFIRMADA&cliente=juan */
    @GetMapping
    public List<ReservaDTO> listar(@RequestParam(required = false) LocalDate fecha,
                                   @RequestParam(required = false) EstadoReserva estado,
                                   @RequestParam(required = false) String cliente) {
        List<Reserva> reservas;
        if (cliente != null && !cliente.isBlank()) {
            reservas = reservaService.buscarPorCliente(cliente);
        } else if (estado != null) {
            reservas = reservaService.findByEstado(estado);
        } else if (fecha != null) {
            reservas = reservaService.findByFecha(fecha);
        } else {
            reservas = reservaService.findAll();
        }
        return reservas.stream().map(this::toDTO).toList();
    }

    /** GET /api/reservas/hoy */
    @GetMapping("/hoy")
    public List<ReservaDTO> listarHoy() {
        return reservaService.findHoy().stream().map(this::toDTO).toList();
    }

    /** GET /api/reservas/{id} */
    @GetMapping("/{id}")
    public ReservaDTO obtener(@PathVariable Long id) {
        Reserva reserva = reservaService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reserva no encontrada"));
        return toDTO(reserva);
    }

    /** POST /api/reservas — crea una nueva reserva */
    @PostMapping
    public ResponseEntity<ReservaDTO> crear(@Valid @RequestBody ReservaDTO dto) {
        Reserva reserva = toEntity(dto);
        try {
            Reserva creada = reservaService.crearReserva(reserva);
            return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(creada));
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    /** PATCH /api/reservas/{id}/confirmar */
    @PatchMapping("/{id}/confirmar")
    public ResponseEntity<Void> confirmar(@PathVariable Long id) {
        reservaService.confirmar(id);
        return ResponseEntity.noContent().build();
    }

    /** PATCH /api/reservas/{id}/cancelar */
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        reservaService.cancelar(id);
        return ResponseEntity.noContent().build();
    }

    /** PATCH /api/reservas/{id}/completar */
    @PatchMapping("/{id}/completar")
    public ResponseEntity<Void> completar(@PathVariable Long id) {
        reservaService.completar(id);
        return ResponseEntity.noContent().build();
    }

    /** DELETE /api/reservas/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        reservaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // --- Mapeo entidad <-> DTO ---

    private ReservaDTO toDTO(Reserva r) {
        return new ReservaDTO(
                r.getId(),
                r.getCancha() != null ? r.getCancha().getId() : null,
                r.getCancha() != null ? r.getCancha().getNombre() : null,
                r.getNombreCliente(),
                r.getTelefonoCliente(),
                r.getFecha(),
                r.getHoraInicio(),
                r.getHoraFin(),
                r.getTotalPrecio(),
                r.getEstado(),
                r.getNotas(),
                r.getCreatedAt(),
                r.getUpdatedAt()
        );
    }

    private Reserva toEntity(ReservaDTO dto) {
        Reserva reserva = new Reserva();
        Cancha cancha = new Cancha();
        cancha.setId(dto.getCanchaId());
        reserva.setCancha(cancha);
        reserva.setNombreCliente(dto.getNombreCliente());
        reserva.setTelefonoCliente(dto.getTelefonoCliente());
        reserva.setFecha(dto.getFecha());
        reserva.setHoraInicio(dto.getHoraInicio());
        reserva.setHoraFin(dto.getHoraFin());
        reserva.setNotas(dto.getNotas());
        return reserva;
    }
}
