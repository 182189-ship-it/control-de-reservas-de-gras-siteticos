package com.curso.canchas.controller;

import com.curso.canchas.model.EstadoCancha;
import com.curso.canchas.service.CanchaService;
import com.curso.canchas.service.PagoService;
import com.curso.canchas.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador del panel principal (dashboard).
 *
 * TODO (Paso 17): Agrega las estadísticas al Model para mostrarlas en el dashboard.
 */
@Controller
public class HomeController {

    private final CanchaService canchaService;
    private final ReservaService reservaService;
    private final PagoService pagoService;

    @Autowired
    public HomeController(CanchaService canchaService,
                          ReservaService reservaService,
                          PagoService pagoService) {
        this.canchaService = canchaService;
        this.reservaService = reservaService;
        this.pagoService = pagoService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("totalCanchas", canchaService.findAll().size());
        model.addAttribute("canchasDisponibles", canchaService.contarDisponibles());
        model.addAttribute("reservasHoy", reservaService.contarReservasHoy());
        model.addAttribute("ingresosTotales", pagoService.calcularIngresosTotales());
        model.addAttribute("reservasRecientes", reservaService.findHoy());
        return "dashboard";
    }
}
