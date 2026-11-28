package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Empresa;
import com.foodtech.pweb.service.EmpresaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/empresas")
public class EmpresaController {

    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("empresas", empresaService.listarTodos());
        return "empresa/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("empresa", new Empresa());
        return "empresa/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("empresa") Empresa empresa, RedirectAttributes redirectAttributes) {
        empresaService.salvar(empresa);
        redirectAttributes.addFlashAttribute("sucesso", "Empresa salva com sucesso!");
        return "redirect:/empresas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return empresaService.buscarPorId(id)
                .map(e -> {
                    model.addAttribute("empresa", e);
                    return "empresa/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Empresa não encontrada.");
                    return "redirect:/empresas";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            empresaService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Empresa excluída com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir a Empresa: existem produtos ou entregas vinculados.");
        }
        return "redirect:/empresas";
    }
}
