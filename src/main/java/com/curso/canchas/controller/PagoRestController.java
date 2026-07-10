package com.curso.canchas.controller;

import com.curso.canchas.dto.PagoDTO;
import com.curso.canchas.dto.RegistrarPagoRequest;
import com.curso.canchas.model.Pago;
import com.curso.canchas.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

/**
 * API REST de Pagos — base path: /api/pagos
 */
@RestController
@RequestMapping("/api/pagos")
public class PagoRestController {

    private final PagoService pagoService;

    @Autowired
    public PagoRestController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    /** GET /api/pagos — lista todos + resumen (ingresos totales, pendientes) */
    @GetMapping
    public List<PagoDTO> listar() {
        return pagoService.findAll().stream().map(this::toDTO).toList();
    }

    /** GET /api/pagos/resumen */
    @GetMapping("/resumen")
    public Map<String, Object> resumen() {
        return Map.of(
                "ingresosTotales", pagoService.calcularIngresosTotales(),
                "pagosPendientes", pagoService.contarPagosPendientes()
        );
    }

    /** GET /api/pagos/{id} */
    @GetMapping("/{id}")
    public PagoDTO obtener(@PathVariable Long id) {
        Pago pago = pagoService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pago no encontrado"));
        return toDTO(pago);
    }

    /** POST /api/pagos/registrar/{reservaId} — registra el pago de una reserva */
    @PostMapping("/registrar/{reservaId}")
    public ResponseEntity<PagoDTO> registrar(@PathVariable Long reservaId,
                                             @Valid @RequestBody RegistrarPagoRequest request) {
        try {
            Pago pago = pagoService.registrarPago(reservaId, request.getMetodoPago());
            return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(pago));
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    /** PATCH /api/pagos/{id}/reembolsar */
    @PatchMapping("/{id}/reembolsar")
    public ResponseEntity<Void> reembolsar(@PathVariable Long id) {
        pagoService.reembolsar(id);
        return ResponseEntity.noContent().build();
    }

    // --- Mapeo entidad <-> DTO ---

    private PagoDTO toDTO(Pago p) {
        return new PagoDTO(
                p.getId(),
                p.getReserva() != null ? p.getReserva().getId() : null,
                p.getReserva() != null ? p.getReserva().getNombreCliente() : null,
                p.getMonto(),
                p.getMetodoPago(),
                p.getEstado(),
                p.getFechaPago(),
                p.getObservaciones(),
                p.getCreatedAt()
        );
    }
}
