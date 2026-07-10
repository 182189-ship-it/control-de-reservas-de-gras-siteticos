package com.curso.canchas.controller;

import com.curso.canchas.model.Cancha;
import com.curso.canchas.model.EstadoCancha;
import com.curso.canchas.service.CanchaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador para gestión de canchas.
 *
 * TODO (Paso 14): Completa los métodos — inyecta datos en el Model
 *                y define las redirecciones correctas.
 */
@Controller
@RequestMapping("/canchas")
public class CanchaController {

    private final CanchaService canchaService;

    @Autowired
    public CanchaController(CanchaService canchaService) {
        this.canchaService = canchaService;
    }

    /** GET /canchas — Lista todas las canchas */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("canchas", canchaService.findAll());
        model.addAttribute("disponibles", canchaService.contarDisponibles());
        return "canchas/lista";
    }

    /** GET /canchas/nueva — Formulario de nueva cancha */
    @GetMapping("/nueva")
    public String formNueva(Model model) {
        model.addAttribute("cancha", new Cancha());
        model.addAttribute("estados", EstadoCancha.values());
        return "canchas/formulario";
    }

    /** POST /canchas — Guarda nueva cancha */
    @PostMapping
    public String guardar(@Valid @ModelAttribute("cancha") Cancha cancha,
                          BindingResult result, Model model,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("estados", EstadoCancha.values());
            return "canchas/formulario";
        }
        canchaService.save(cancha);
        redirectAttributes.addFlashAttribute("success", "Cancha registrada exitosamente");
        return "redirect:/canchas";
    }

    /** GET /canchas/{id}/editar */
    @GetMapping("/{id}/editar")
    public String formEditar(@PathVariable Long id, Model model,
                             RedirectAttributes redirectAttributes) {
        return canchaService.findById(id)
                .map(cancha -> {
                    model.addAttribute("cancha", cancha);
                    model.addAttribute("estados", EstadoCancha.values());
                    return "canchas/formulario";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Cancha no encontrada");
                    return "redirect:/canchas";
                });
    }

    /** POST /canchas/{id} — Actualiza cancha */
    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("cancha") Cancha cancha,
                             BindingResult result, Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("estados", EstadoCancha.values());
            return "canchas/formulario";
        }
        canchaService.update(id, cancha);
        redirectAttributes.addFlashAttribute("success", "Cancha actualizada exitosamente");
        return "redirect:/canchas";
    }

    /** POST /canchas/{id}/estado — Cambia estado de la cancha */
    @PostMapping("/{id}/estado")
    public String cambiarEstado(@PathVariable Long id,
                                @RequestParam EstadoCancha estado,
                                RedirectAttributes redirectAttributes) {
        canchaService.cambiarEstado(id, estado);
        redirectAttributes.addFlashAttribute("success", "Estado actualizado");
        return "redirect:/canchas";
    }

    /** POST /canchas/{id}/eliminar */
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        canchaService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Cancha eliminada");
        return "redirect:/canchas";
    }
}
