package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.OperacaoLogistica;
import com.foodtech.pweb.service.FoodtechService;
import com.foodtech.pweb.service.OperacaoLogisticaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/logistica")
public class OperacaoLogisticaController {

    private final OperacaoLogisticaService logisticaService;
    private final FoodtechService foodtechService;

    public OperacaoLogisticaController(OperacaoLogisticaService logisticaService, FoodtechService foodtechService) {
        this.logisticaService = logisticaService;
        this.foodtechService = foodtechService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("operacoes", logisticaService.listarTodos());
        return "operacaologistica/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("operacao", new OperacaoLogistica());
        model.addAttribute("foodtechs", foodtechService.listarTodos());
        return "operacaologistica/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("operacao") OperacaoLogistica operacao, RedirectAttributes redirectAttributes) {
        logisticaService.salvar(operacao);
        redirectAttributes.addFlashAttribute("sucesso", "Operação logística registrada com sucesso!");
        return "redirect:/logistica";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return logisticaService.buscarPorId(id)
                .map(op -> {
                    model.addAttribute("operacao", op);
                    model.addAttribute("foodtechs", foodtechService.listarTodos());
                    return "operacaologistica/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Registro não encontrado.");
                    return "redirect:/logistica";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        logisticaService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Registro de operação logística excluído com sucesso!");
        return "redirect:/logistica";
    }
}
