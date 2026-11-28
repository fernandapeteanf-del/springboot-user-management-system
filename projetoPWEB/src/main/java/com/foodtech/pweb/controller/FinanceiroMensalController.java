package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.FinanceiroMensal;
import com.foodtech.pweb.service.FinanceiroMensalService;
import com.foodtech.pweb.service.FoodtechService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/financeiro")
public class FinanceiroMensalController {

    private final FinanceiroMensalService financeiroService;
    private final FoodtechService foodtechService;

    public FinanceiroMensalController(FinanceiroMensalService financeiroService, FoodtechService foodtechService) {
        this.financeiroService = financeiroService;
        this.foodtechService = foodtechService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("demonstrativos", financeiroService.listarTodos());
        return "financeiromensal/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("financeiro", new FinanceiroMensal());
        model.addAttribute("foodtechs", foodtechService.listarTodos());
        return "financeiromensal/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("financeiro") FinanceiroMensal financeiro, RedirectAttributes redirectAttributes) {
        financeiroService.salvar(financeiro);
        redirectAttributes.addFlashAttribute("sucesso", "Demonstrativo financeiro salvo com sucesso!");
        return "redirect:/financeiro";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return financeiroService.buscarPorId(id)
                .map(fin -> {
                    model.addAttribute("financeiro", fin);
                    model.addAttribute("foodtechs", foodtechService.listarTodos());
                    return "financeiromensal/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Demonstrativo não encontrado.");
                    return "redirect:/financeiro";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        financeiroService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Demonstrativo financeiro excluído com sucesso!");
        return "redirect:/financeiro";
    }
}
