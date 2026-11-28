package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Entrega;
import com.foodtech.pweb.service.EmpresaService;
import com.foodtech.pweb.service.EntregaService;
import com.foodtech.pweb.service.PedidoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/entregas")
public class EntregaController {

    private final EntregaService entregaService;
    private final PedidoService pedidoService;
    private final EmpresaService empresaService;

    public EntregaController(EntregaService entregaService, PedidoService pedidoService, EmpresaService empresaService) {
        this.entregaService = entregaService;
        this.pedidoService = pedidoService;
        this.empresaService = empresaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("entregas", entregaService.listarTodos());
        return "entrega/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("entrega", new Entrega());
        carregarCombos(model);
        return "entrega/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("entrega") Entrega entrega, RedirectAttributes redirectAttributes) {
        entregaService.salvar(entrega);
        redirectAttributes.addFlashAttribute("sucesso", "Entrega salva com sucesso!");
        return "redirect:/entregas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return entregaService.buscarPorId(id)
                .map(e -> {
                    model.addAttribute("entrega", e);
                    carregarCombos(model);
                    return "entrega/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Entrega não encontrada.");
                    return "redirect:/entregas";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        entregaService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Entrega excluída com sucesso!");
        return "redirect:/entregas";
    }

    private void carregarCombos(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        model.addAttribute("empresas", empresaService.listarTodos());
    }
}
