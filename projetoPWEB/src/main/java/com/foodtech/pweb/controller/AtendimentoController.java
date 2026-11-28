package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Atendimento;
import com.foodtech.pweb.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/atendimentos")
public class AtendimentoController {

    private final AtendimentoService atendimentoService;
    private final ClienteService clienteService;
    private final FoodtechService foodtechService;
    private final PedidoService pedidoService;
    private final AssinaturaService assinaturaService;

    public AtendimentoController(AtendimentoService atendimentoService, ClienteService clienteService,
                                 FoodtechService foodtechService, PedidoService pedidoService,
                                 AssinaturaService assinaturaService) {
        this.atendimentoService = atendimentoService;
        this.clienteService = clienteService;
        this.foodtechService = foodtechService;
        this.pedidoService = pedidoService;
        this.assinaturaService = assinaturaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("atendimentos", atendimentoService.listarTodos());
        return "atendimento/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("atendimento", new Atendimento());
        carregarCombos(model);
        return "atendimento/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("atendimento") Atendimento atendimento, RedirectAttributes redirectAttributes) {
        atendimentoService.salvar(atendimento);
        redirectAttributes.addFlashAttribute("sucesso", "Atendimento registrado com sucesso!");
        return "redirect:/atendimentos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return atendimentoService.buscarPorId(id)
                .map(a -> {
                    model.addAttribute("atendimento", a);
                    carregarCombos(model);
                    return "atendimento/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Atendimento não encontrado.");
                    return "redirect:/atendimentos";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        atendimentoService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Atendimento excluído com sucesso!");
        return "redirect:/atendimentos";
    }

    private void carregarCombos(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("foodtechs", foodtechService.listarTodos());
        model.addAttribute("pedidos", pedidoService.listarTodos());
        model.addAttribute("assinaturas", assinaturaService.listarTodos());
    }
}
