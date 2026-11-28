package com.foodtech.pweb.controller;

import com.foodtech.pweb.dto.AlterarSenhaDTO;
import com.foodtech.pweb.dto.PerfilFormDTO;
import com.foodtech.pweb.entity.Usuario;
import com.foodtech.pweb.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador de perfil do usuário autenticado (disponível para ADMIN e USER).
 */
@Controller
@RequestMapping("/perfil")
@PreAuthorize("isAuthenticated()")
public class PerfilController {

    private final UsuarioService usuarioService;

    public PerfilController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String visualizar(Authentication authentication, Model model) {
        Usuario usuario = usuarioService.buscarPorUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Usuário autenticado não encontrado."));

        if (!model.containsAttribute("perfilForm")) {
            PerfilFormDTO perfilForm = new PerfilFormDTO();
            perfilForm.setNomeCompleto(usuario.getNomeCompleto());
            perfilForm.setEmail(usuario.getEmail());
            model.addAttribute("perfilForm", perfilForm);
        }
        if (!model.containsAttribute("alterarSenhaForm")) {
            model.addAttribute("alterarSenhaForm", new AlterarSenhaDTO());
        }
        model.addAttribute("usuarioPerfil", usuario);
        return "perfil/index";
    }

    @PostMapping("/atualizar")
    public String atualizarDados(@Valid @ModelAttribute("perfilForm") PerfilFormDTO perfilForm,
                                 BindingResult bindingResult,
                                 Authentication authentication,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            carregarContextoPerfil(authentication, model, perfilForm, new AlterarSenhaDTO());
            return "perfil/index";
        }
        try {
            usuarioService.atualizarPerfil(authentication.getName(), perfilForm);
            redirectAttributes.addFlashAttribute("sucesso", "Dados do perfil atualizados com sucesso!");
            return "redirect:/perfil";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            carregarContextoPerfil(authentication, model, perfilForm, new AlterarSenhaDTO());
            return "perfil/index";
        }
    }

    @PostMapping("/senha")
    public String alterarSenha(@Valid @ModelAttribute("alterarSenhaForm") AlterarSenhaDTO alterarSenhaForm,
                               BindingResult bindingResult,
                               Authentication authentication,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            carregarContextoPerfil(authentication, model, null, alterarSenhaForm);
            return "perfil/index";
        }
        try {
            usuarioService.alterarSenha(authentication.getName(), alterarSenhaForm);
            redirectAttributes.addFlashAttribute("sucesso", "Senha alterada com sucesso!");
            return "redirect:/perfil";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            carregarContextoPerfil(authentication, model, null, alterarSenhaForm);
            return "perfil/index";
        }
    }

    private void carregarContextoPerfil(Authentication authentication, Model model,
                                        PerfilFormDTO perfilForm, AlterarSenhaDTO senhaForm) {
        Usuario usuario = usuarioService.buscarPorUsername(authentication.getName()).orElse(null);
        model.addAttribute("usuarioPerfil", usuario);
        if (perfilForm == null && usuario != null) {
            PerfilFormDTO form = new PerfilFormDTO();
            form.setNomeCompleto(usuario.getNomeCompleto());
            form.setEmail(usuario.getEmail());
            model.addAttribute("perfilForm", form);
        }
        model.addAttribute("alterarSenhaForm", senhaForm);
    }
}
