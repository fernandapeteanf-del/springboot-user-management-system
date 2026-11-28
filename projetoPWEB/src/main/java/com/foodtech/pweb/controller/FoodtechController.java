package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Foodtech;
import com.foodtech.pweb.service.FoodtechService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/foodtechs")
public class FoodtechController {

    private final FoodtechService foodtechService;

    public FoodtechController(FoodtechService foodtechService) {
        this.foodtechService = foodtechService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("foodtechs", foodtechService.listarTodos());
        return "foodtech/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("foodtech", new Foodtech());
        return "foodtech/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("foodtech") Foodtech foodtech,
                         BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "foodtech/form";
        }
        foodtechService.salvar(foodtech);
        redirectAttributes.addFlashAttribute("sucesso", "Foodtech salva com sucesso!");
        return "redirect:/foodtechs";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return foodtechService.buscarPorId(id)
                .map(f -> {
                    model.addAttribute("foodtech", f);
                    return "foodtech/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Foodtech não encontrada.");
                    return "redirect:/foodtechs";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            foodtechService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Foodtech excluída com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir a Foodtech: possui registros vinculados.");
        }
        return "redirect:/foodtechs";
    }
}
