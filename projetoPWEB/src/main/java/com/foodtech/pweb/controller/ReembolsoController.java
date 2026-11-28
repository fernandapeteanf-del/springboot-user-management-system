package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Reembolso;
import com.foodtech.pweb.service.PagamentoService;
import com.foodtech.pweb.service.ReembolsoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reembolsos")
public class ReembolsoController {

    private final ReembolsoService reembolsoService;
    private final PagamentoService pagamentoService;

    public ReembolsoController(ReembolsoService reembolsoService, PagamentoService pagamentoService) {
        this.reembolsoService = reembolsoService;
        this.pagamentoService = pagamentoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reembolsos", reembolsoService.listarTodos());
        return "reembolso/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("reembolso", new Reembolso());
        model.addAttribute("pagamentos", pagamentoService.listarTodos());
        return "reembolso/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("reembolso") Reembolso reembolso, RedirectAttributes redirectAttributes) {
        reembolsoService.salvar(reembolso);
        redirectAttributes.addFlashAttribute("sucesso", "Reembolso salvo com sucesso!");
        return "redirect:/reembolsos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return reembolsoService.buscarPorId(id)
                .map(r -> {
                    model.addAttribute("reembolso", r);
                    model.addAttribute("pagamentos", pagamentoService.listarTodos());
                    return "reembolso/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Reembolso não encontrado.");
                    return "redirect:/reembolsos";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        reembolsoService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Reembolso excluído com sucesso!");
        return "redirect:/reembolsos";
    }
}
