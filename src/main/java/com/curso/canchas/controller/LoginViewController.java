package com.curso.canchas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Solo sirve la vista /login. El POST del formulario lo procesa
 * Spring Security automáticamente (ver SecurityConfig.formLogin()).
 */
@Controller
public class LoginViewController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}
