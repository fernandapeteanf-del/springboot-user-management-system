package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Assinatura;
import com.foodtech.pweb.service.AssinaturaService;
import com.foodtech.pweb.service.ClienteService;
import com.foodtech.pweb.service.FoodtechService;
import com.foodtech.pweb.service.PlanoAssinaturaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/assinaturas")
public class AssinaturaController {

    private final AssinaturaService assinaturaService;
    private final ClienteService clienteService;
    private final FoodtechService foodtechService;
    private final PlanoAssinaturaService planoService;

    public AssinaturaController(AssinaturaService assinaturaService, ClienteService clienteService,
                                FoodtechService foodtechService, PlanoAssinaturaService planoService) {
        this.assinaturaService = assinaturaService;
        this.clienteService = clienteService;
        this.foodtechService = foodtechService;
        this.planoService = planoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("assinaturas", assinaturaService.listarTodos());
        return "assinatura/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("assinatura", new Assinatura());
        carregarCombos(model);
        return "assinatura/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("assinatura") Assinatura assinatura, RedirectAttributes redirectAttributes) {
        assinaturaService.salvar(assinatura);
        redirectAttributes.addFlashAttribute("sucesso", "Assinatura salva com sucesso!");
        return "redirect:/assinaturas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return assinaturaService.buscarPorId(id)
                .map(a -> {
                    model.addAttribute("assinatura", a);
                    carregarCombos(model);
                    return "assinatura/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Assinatura não encontrada.");
                    return "redirect:/assinaturas";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        assinaturaService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Assinatura excluída com sucesso!");
        return "redirect:/assinaturas";
    }

    private void carregarCombos(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("foodtechs", foodtechService.listarTodos());
        model.addAttribute("planos", planoService.listarTodos());
    }
}
