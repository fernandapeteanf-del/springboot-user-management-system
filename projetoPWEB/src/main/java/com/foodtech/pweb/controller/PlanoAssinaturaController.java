package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.PlanoAssinatura;
import com.foodtech.pweb.service.FoodtechService;
import com.foodtech.pweb.service.PlanoAssinaturaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/planos-assinatura")
public class PlanoAssinaturaController {

    private final PlanoAssinaturaService planoService;
    private final FoodtechService foodtechService;

    public PlanoAssinaturaController(PlanoAssinaturaService planoService, FoodtechService foodtechService) {
        this.planoService = planoService;
        this.foodtechService = foodtechService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("planos", planoService.listarTodos());
        return "planoassinatura/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("plano", new PlanoAssinatura());
        model.addAttribute("foodtechs", foodtechService.listarTodos());
        return "planoassinatura/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("plano") PlanoAssinatura plano, RedirectAttributes redirectAttributes) {
        planoService.salvar(plano);
        redirectAttributes.addFlashAttribute("sucesso", "Plano de assinatura salvo com sucesso!");
        return "redirect:/planos-assinatura";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return planoService.buscarPorId(id)
                .map(p -> {
                    model.addAttribute("plano", p);
                    model.addAttribute("foodtechs", foodtechService.listarTodos());
                    return "planoassinatura/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Plano não encontrado.");
                    return "redirect:/planos-assinatura";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            planoService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Plano excluído com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o plano: há assinaturas ativas vinculadas.");
        }
        return "redirect:/planos-assinatura";
    }
}
