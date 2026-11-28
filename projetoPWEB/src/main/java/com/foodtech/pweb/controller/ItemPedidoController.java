package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.ItemPedido;
import com.foodtech.pweb.service.ItemPedidoService;
import com.foodtech.pweb.service.PedidoService;
import com.foodtech.pweb.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/itens-pedido")
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;
    private final PedidoService pedidoService;
    private final ProdutoService produtoService;

    public ItemPedidoController(ItemPedidoService itemPedidoService, PedidoService pedidoService, ProdutoService produtoService) {
        this.itemPedidoService = itemPedidoService;
        this.pedidoService = pedidoService;
        this.produtoService = produtoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("itens", itemPedidoService.listarTodos());
        return "itempedido/lista";
    }

    @GetMapping("/novo")
    public String novo(@RequestParam(value = "pedidoId", required = false) Long pedidoId, Model model) {
        ItemPedido item = new ItemPedido();
        if (pedidoId != null) {
            pedidoService.buscarPorId(pedidoId).ifPresent(item::setPedido);
        }
        model.addAttribute("itemPedido", item);
        carregarCombos(model);
        return "itempedido/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("itemPedido") ItemPedido itemPedido, RedirectAttributes redirectAttributes) {
        ItemPedido salvo = itemPedidoService.salvar(itemPedido);
        redirectAttributes.addFlashAttribute("sucesso", "Item de pedido salvo com sucesso!");
        if (salvo.getPedido() != null) {
            return "redirect:/pedidos/" + salvo.getPedido().getId();
        }
        return "redirect:/itens-pedido";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return itemPedidoService.buscarPorId(id)
                .map(item -> {
                    model.addAttribute("itemPedido", item);
                    carregarCombos(model);
                    return "itempedido/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Item não encontrado.");
                    return "redirect:/itens-pedido";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id,
                          @RequestParam(value = "pedidoId", required = false) Long pedidoId,
                          RedirectAttributes redirectAttributes) {
        try {
            itemPedidoService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Item excluído com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao excluir item de pedido.");
        }
        if (pedidoId != null) {
            return "redirect:/pedidos/" + pedidoId;
        }
        return "redirect:/itens-pedido";
    }

    private void carregarCombos(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        model.addAttribute("produtos", produtoService.listarTodos());
    }
}
