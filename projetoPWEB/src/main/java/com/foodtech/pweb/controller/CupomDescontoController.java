package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.CupomDesconto;
import com.foodtech.pweb.service.CupomDescontoService;
import com.foodtech.pweb.service.FoodtechService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cupons")
public class CupomDescontoController {

    private final CupomDescontoService cupomService;
    private final FoodtechService foodtechService;

    public CupomDescontoController(CupomDescontoService cupomService, FoodtechService foodtechService) {
        this.cupomService = cupomService;
        this.foodtechService = foodtechService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cupons", cupomService.listarTodos());
        return "cupomdesconto/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("cupom", new CupomDesconto());
        model.addAttribute("foodtechs", foodtechService.listarTodos());
        return "cupomdesconto/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("cupom") CupomDesconto cupom,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("foodtechs", foodtechService.listarTodos());
            return "cupomdesconto/form";
        }
        try {
            cupomService.salvar(cupom);
            redirectAttributes.addFlashAttribute("sucesso", "Cupom de desconto salvo com sucesso!");
            return "redirect:/cupons";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("foodtechs", foodtechService.listarTodos());
            return "cupomdesconto/form";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return cupomService.buscarPorId(id)
                .map(c -> {
                    model.addAttribute("cupom", c);
                    model.addAttribute("foodtechs", foodtechService.listarTodos());
                    return "cupomdesconto/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Cupom não encontrado.");
                    return "redirect:/cupons";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            cupomService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Cupom excluído com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o cupom: vinculado a pedidos existentes.");
        }
        return "redirect:/cupons";
    }
}
