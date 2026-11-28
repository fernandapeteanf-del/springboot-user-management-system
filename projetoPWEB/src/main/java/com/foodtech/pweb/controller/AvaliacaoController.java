package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Avaliacao;
import com.foodtech.pweb.service.AvaliacaoService;
import com.foodtech.pweb.service.ClienteService;
import com.foodtech.pweb.service.PedidoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

    private final AvaliacaoService avaliacaoService;
    private final PedidoService pedidoService;
    private final ClienteService clienteService;

    public AvaliacaoController(AvaliacaoService avaliacaoService, PedidoService pedidoService, ClienteService clienteService) {
        this.avaliacaoService = avaliacaoService;
        this.pedidoService = pedidoService;
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("avaliacoes", avaliacaoService.listarTodos());
        return "avaliacao/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("avaliacao", new Avaliacao());
        carregarCombos(model);
        return "avaliacao/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("avaliacao") Avaliacao avaliacao, RedirectAttributes redirectAttributes) {
        avaliacaoService.salvar(avaliacao);
        redirectAttributes.addFlashAttribute("sucesso", "Avaliação salva com sucesso!");
        return "redirect:/avaliacoes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return avaliacaoService.buscarPorId(id)
                .map(a -> {
                    model.addAttribute("avaliacao", a);
                    carregarCombos(model);
                    return "avaliacao/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Avaliação não encontrada.");
                    return "redirect:/avaliacoes";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        avaliacaoService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Avaliação excluída com sucesso!");
        return "redirect:/avaliacoes";
    }

    private void carregarCombos(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        model.addAttribute("clientes", clienteService.listarTodos());
    }
}
