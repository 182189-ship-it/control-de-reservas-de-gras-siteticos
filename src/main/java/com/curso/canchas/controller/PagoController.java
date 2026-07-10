package com.curso.canchas.controller;

import com.curso.canchas.service.PagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador para gestión de pagos.
 *
 * TODO (Paso 16): Completa los métodos del controlador.
 */
@Controller
@RequestMapping("/pagos")
public class PagoController {

    private final PagoService pagoService;

    @Autowired
    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    /** GET /pagos — Lista todos los pagos e ingresos totales */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pagos", pagoService.findAll());
        model.addAttribute("ingresosTotales", pagoService.calcularIngresosTotales());
        model.addAttribute("pagosPendientes", pagoService.contarPagosPendientes());
        return "pagos/lista";
    }

    /** POST /pagos/registrar/{reservaId} — Registra el pago de una reserva */
    @PostMapping("/registrar/{reservaId}")
    public String registrar(@PathVariable Long reservaId,
                            @RequestParam String metodoPago,
                            RedirectAttributes redirectAttributes) {
        pagoService.registrarPago(reservaId, metodoPago);
        redirectAttributes.addFlashAttribute("success", "Pago registrado. Reserva confirmada.");
        return "redirect:/reservas";
    }

    /** POST /pagos/{id}/reembolsar */
    @PostMapping("/{id}/reembolsar")
    public String reembolsar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        pagoService.reembolsar(id);
        redirectAttributes.addFlashAttribute("success", "Pago reembolsado");
        return "redirect:/pagos";
    }
}
