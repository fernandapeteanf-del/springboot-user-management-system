package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.PerfilUsuario;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador de entrada que direciona o usuário autenticado para o dashboard do seu perfil.
 */
@Controller
public class HomeController {

    @GetMapping({"/", "/dashboard"})
    public String redirecionarDashboard(Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login";
        }
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> PerfilUsuario.ADMIN.getAuthority().equals(a.getAuthority()));
        return isAdmin ? "redirect:/admin/dashboard" : "redirect:/user/dashboard";
    }
}
