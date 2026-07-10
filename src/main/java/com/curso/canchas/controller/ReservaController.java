package com.curso.canchas.controller;

import com.curso.canchas.model.Reserva;
import com.curso.canchas.service.CanchaService;
import com.curso.canchas.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

/**
 * Controlador para gestión de reservas.
 *
 * TODO (Paso 15): Completa los métodos del controlador.
 */
@Controller
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;
    private final CanchaService canchaService;

    @Autowired
    public ReservaController(ReservaService reservaService, CanchaService canchaService) {
        this.reservaService = reservaService;
        this.canchaService = canchaService;
    }

    /** GET /reservas — Lista de reservas (hoy por defecto) */
    @GetMapping
    public String listar(@RequestParam(required = false)
                         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                         Model model) {
        LocalDate fechaConsulta = (fecha != null) ? fecha : LocalDate.now();
        model.addAttribute("reservas", reservaService.findByFecha(fechaConsulta));
        model.addAttribute("fechaConsulta", fechaConsulta);
        model.addAttribute("totalHoy", reservaService.contarReservasHoy());
        return "reservas/lista";
    }

    /** GET /reservas/nueva — Formulario nueva reserva */
    @GetMapping("/nueva")
    public String formNueva(Model model) {
        model.addAttribute("reserva", new Reserva());
        model.addAttribute("canchas", canchaService.findAll());
        return "reservas/formulario";
    }

    /** POST /reservas — Guarda nueva reserva */
    @PostMapping
    public String guardar(@Valid @ModelAttribute("reserva") Reserva reserva,
                          BindingResult result, Model model,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("canchas", canchaService.findAll());
            return "reservas/formulario";
        }
        try {
            reservaService.crearReserva(reserva);
            redirectAttributes.addFlashAttribute("success", "Reserva creada exitosamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/reservas/nueva";
        }
        return "redirect:/reservas";
    }

    /** POST /reservas/{id}/confirmar */
    @PostMapping("/{id}/confirmar")
    public String confirmar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reservaService.confirmar(id);
        redirectAttributes.addFlashAttribute("success", "Reserva confirmada");
        return "redirect:/reservas";
    }

    /** POST /reservas/{id}/cancelar */
    @PostMapping("/{id}/cancelar")
    public String cancelar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reservaService.cancelar(id);
        redirectAttributes.addFlashAttribute("success", "Reserva cancelada");
        return "redirect:/reservas";
    }

    /** POST /reservas/{id}/completar */
    @PostMapping("/{id}/completar")
    public String completar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reservaService.completar(id);
        redirectAttributes.addFlashAttribute("success", "Reserva marcada como completada");
        return "redirect:/reservas";
    }

    /** POST /reservas/{id}/eliminar */
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reservaService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Reserva eliminada");
        return "redirect:/reservas";
    }
}
