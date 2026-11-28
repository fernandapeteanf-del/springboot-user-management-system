package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.HistoricoStatusPedido;
import com.foodtech.pweb.service.HistoricoStatusPedidoService;
import com.foodtech.pweb.service.PedidoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/historico-status")
public class HistoricoStatusPedidoController {

    private final HistoricoStatusPedidoService historicoService;
    private final PedidoService pedidoService;

    public HistoricoStatusPedidoController(HistoricoStatusPedidoService historicoService, PedidoService pedidoService) {
        this.historicoService = historicoService;
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("historicos", historicoService.listarTodos());
        return "historicostatus/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("historico", new HistoricoStatusPedido());
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "historicostatus/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("historico") HistoricoStatusPedido historico, RedirectAttributes redirectAttributes) {
        historicoService.salvar(historico);
        redirectAttributes.addFlashAttribute("sucesso", "Histórico de status salvo com sucesso!");
        return "redirect:/historico-status";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return historicoService.buscarPorId(id)
                .map(h -> {
                    model.addAttribute("historico", h);
                    model.addAttribute("pedidos", pedidoService.listarTodos());
                    return "historicostatus/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Histórico não encontrado.");
                    return "redirect:/historico-status";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        historicoService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Histórico excluído com sucesso!");
        return "redirect:/historico-status";
    }
}
