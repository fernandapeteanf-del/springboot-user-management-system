package com.foodtech.pweb.controller;

import com.foodtech.pweb.dto.UsuarioFormDTO;
import com.foodtech.pweb.entity.PerfilUsuario;
import com.foodtech.pweb.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador administrativo de gestão de usuários (acesso exclusivo ao perfil ADMIN).
 */
@Controller
@RequestMapping("/admin/usuarios")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUsuarioController {

    private final UsuarioService usuarioService;

    public AdminUsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("totalAdmins", usuarioService.contarPorPerfilAtivo(PerfilUsuario.ADMIN));
        model.addAttribute("totalUsers", usuarioService.contarPorPerfilAtivo(PerfilUsuario.USER));
        return "admin/usuarios/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("usuarioForm", new UsuarioFormDTO());
        model.addAttribute("perfis", PerfilUsuario.values());
        return "admin/usuarios/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return usuarioService.buscarPorId(id)
                .map(u -> {
                    model.addAttribute("usuarioForm", usuarioService.converterParaFormDTO(u));
                    model.addAttribute("perfis", PerfilUsuario.values());
                    return "admin/usuarios/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Usuário não encontrado.");
                    return "redirect:/admin/usuarios";
                });
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("usuarioForm") UsuarioFormDTO usuarioForm,
                         BindingResult bindingResult,
                         Authentication authentication,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        boolean isCriacao = usuarioForm.getId() == null;
        if (isCriacao && (usuarioForm.getSenha() == null || usuarioForm.getSenha().trim().length() < 6)) {
            bindingResult.rejectValue("senha", "senha.obrigatoria",
                    "A senha inicial é obrigatória e deve ter no mínimo 6 caracteres.");
        } else if (!isCriacao && usuarioForm.getSenha() != null && !usuarioForm.getSenha().isBlank()
                && usuarioForm.getSenha().trim().length() < 6) {
            bindingResult.rejectValue("senha", "senha.curta",
                    "A nova senha deve ter no mínimo 6 caracteres.");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("perfis", PerfilUsuario.values());
            return "admin/usuarios/form";
        }

        try {
            if (isCriacao) {
                usuarioService.criar(usuarioForm);
                redirectAttributes.addFlashAttribute("sucesso", "Usuário cadastrado com sucesso!");
            } else {
                usuarioService.atualizar(usuarioForm.getId(), usuarioForm, authentication.getName());
                redirectAttributes.addFlashAttribute("sucesso", "Usuário atualizado com sucesso!");
            }
            return "redirect:/admin/usuarios";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("perfis", PerfilUsuario.values());
            return "admin/usuarios/form";
        }
    }

    @PostMapping("/{id}/status")
    public String alternarStatus(@PathVariable("id") Long id,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        try {
            usuarioService.alternarStatus(id, authentication.getName());
            redirectAttributes.addFlashAttribute("sucesso", "Status do usuário alterado com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/admin/usuarios";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable("id") Long id,
                          Authentication authentication,
                          RedirectAttributes redirectAttributes) {
        try {
            usuarioService.excluir(id, authentication.getName());
            redirectAttributes.addFlashAttribute("sucesso", "Usuário excluído com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/admin/usuarios";
    }
}
