package com.curso.canchas.controller;

import com.curso.canchas.dto.CambiarEstadoRequest;
import com.curso.canchas.dto.CanchaDTO;
import com.curso.canchas.model.Cancha;
import com.curso.canchas.model.EstadoCancha;
import com.curso.canchas.service.CanchaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * API REST de Canchas — pensada para ser consumida por el futuro frontend
 * Angular (o para probarse desde Postman).
 *
 * Base path: /api/canchas
 */
@RestController
@RequestMapping("/api/canchas")
public class CanchaRestController {

    private final CanchaService canchaService;

    @Autowired
    public CanchaRestController(CanchaService canchaService) {
        this.canchaService = canchaService;
    }

    /** GET /api/canchas — lista todas (opcionalmente filtra por estado) */
    @GetMapping
    public List<CanchaDTO> listar(@RequestParam(required = false) EstadoCancha estado) {
        List<Cancha> canchas = (estado != null)
                ? canchaService.findByEstado(estado)
                : canchaService.findAll();
        return canchas.stream().map(this::toDTO).toList();
    }

    /** GET /api/canchas/{id} */
    @GetMapping("/{id}")
    public CanchaDTO obtener(@PathVariable Long id) {
        Cancha cancha = canchaService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cancha no encontrada"));
        return toDTO(cancha);
    }

    /** POST /api/canchas — crea una nueva cancha */
    @PostMapping
    public ResponseEntity<CanchaDTO> crear(@Valid @RequestBody CanchaDTO dto) {
        Cancha cancha = toEntity(dto);
        Cancha guardada = canchaService.save(cancha);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(guardada));
    }

    /** PUT /api/canchas/{id} — actualiza una cancha existente */
    @PutMapping("/{id}")
    public CanchaDTO actualizar(@PathVariable Long id, @Valid @RequestBody CanchaDTO dto) {
        Cancha datos = toEntity(dto);
        Cancha actualizada = canchaService.update(id, datos);
        return toDTO(actualizada);
    }

    /** PATCH /api/canchas/{id}/estado — cambia solo el estado */
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstado(@PathVariable Long id,
                                              @Valid @RequestBody CambiarEstadoRequest request) {
        canchaService.cambiarEstado(id, request.getEstado());
        return ResponseEntity.noContent().build();
    }

    /** DELETE /api/canchas/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        canchaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // --- Mapeo entidad <-> DTO ---

    private CanchaDTO toDTO(Cancha c) {
        return new CanchaDTO(c.getId(), c.getNombre(), c.getDescripcion(),
                c.getTamanio(), c.getPrecioHora(), c.getEstado());
    }

    private Cancha toEntity(CanchaDTO dto) {
        Cancha cancha = new Cancha();
        cancha.setNombre(dto.getNombre());
        cancha.setDescripcion(dto.getDescripcion());
        cancha.setTamanio(dto.getTamanio());
        cancha.setPrecioHora(dto.getPrecioHora());
        if (dto.getEstado() != null) {
            cancha.setEstado(dto.getEstado());
        }
        return cancha;
    }
}
