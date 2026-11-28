package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Pedido;
import com.foodtech.pweb.service.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final ClienteService clienteService;
    private final FoodtechService foodtechService;
    private final CupomDescontoService cupomService;

    public PedidoController(PedidoService pedidoService, ClienteService clienteService,
                            FoodtechService foodtechService, CupomDescontoService cupomService) {
        this.pedidoService = pedidoService;
        this.clienteService = clienteService;
        this.foodtechService = foodtechService;
        this.cupomService = cupomService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "pedido/lista";
    }

    @GetMapping("/{id}")
    public String detalhes(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return pedidoService.buscarPorId(id)
                .map(p -> {
                    model.addAttribute("pedido", p);
                    return "pedido/detalhes";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Pedido não encontrado.");
                    return "redirect:/pedidos";
                });
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("pedido", new Pedido());
        carregarCombos(model);
        return "pedido/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("pedido") Pedido pedido,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            carregarCombos(model);
            return "pedido/form";
        }
        pedidoService.salvar(pedido);
        redirectAttributes.addFlashAttribute("sucesso", "Pedido salvo com sucesso!");
        return "redirect:/pedidos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return pedidoService.buscarPorId(id)
                .map(p -> {
                    model.addAttribute("pedido", p);
                    carregarCombos(model);
                    return "pedido/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Pedido não encontrado.");
                    return "redirect:/pedidos";
                });
    }

    @PostMapping("/{id}/status")
    public String atualizarStatus(@PathVariable("id") Long id,
                                  @RequestParam("statusNovo") String statusNovo,
                                  @RequestParam(value = "motivo", required = false) String motivo,
                                  @RequestParam(value = "responsavel", required = false) String responsavel,
                                  RedirectAttributes redirectAttributes) {
        pedidoService.atualizarStatus(id, statusNovo, motivo, responsavel);
        redirectAttributes.addFlashAttribute("sucesso", "Status do pedido atualizado para: " + statusNovo);
        return "redirect:/pedidos/" + id;
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            pedidoService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Pedido excluído com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o Pedido.");
        }
        return "redirect:/pedidos";
    }

    private void carregarCombos(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("foodtechs", foodtechService.listarTodos());
        model.addAttribute("cupons", cupomService.listarAtivos());
    }
}
