package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Pagamento;
import com.foodtech.pweb.service.PagamentoService;
import com.foodtech.pweb.service.PedidoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pagamentos")
public class PagamentoController {

    private final PagamentoService pagamentoService;
    private final PedidoService pedidoService;

    public PagamentoController(PagamentoService pagamentoService, PedidoService pedidoService) {
        this.pagamentoService = pagamentoService;
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pagamentos", pagamentoService.listarTodos());
        return "pagamento/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("pagamento", new Pagamento());
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "pagamento/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("pagamento") Pagamento pagamento, RedirectAttributes redirectAttributes) {
        pagamentoService.salvar(pagamento);
        redirectAttributes.addFlashAttribute("sucesso", "Pagamento registrado com sucesso!");
        return "redirect:/pagamentos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return pagamentoService.buscarPorId(id)
                .map(p -> {
                    model.addAttribute("pagamento", p);
                    model.addAttribute("pedidos", pedidoService.listarTodos());
                    return "pagamento/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Pagamento não encontrado.");
                    return "redirect:/pagamentos";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            pagamentoService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Pagamento excluído com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o pagamento.");
        }
        return "redirect:/pagamentos";
    }
}
