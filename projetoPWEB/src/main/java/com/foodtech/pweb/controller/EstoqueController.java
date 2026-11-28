package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Estoque;
import com.foodtech.pweb.service.EstoqueService;
import com.foodtech.pweb.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/estoques")
public class EstoqueController {

    private final EstoqueService estoqueService;
    private final ProdutoService produtoService;

    public EstoqueController(EstoqueService estoqueService, ProdutoService produtoService) {
        this.estoqueService = estoqueService;
        this.produtoService = produtoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("estoques", estoqueService.listarTodos());
        return "estoque/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("estoque", new Estoque());
        model.addAttribute("produtos", produtoService.listarTodos());
        return "estoque/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("estoque") Estoque estoque, RedirectAttributes redirectAttributes) {
        estoqueService.salvar(estoque);
        redirectAttributes.addFlashAttribute("sucesso", "Estoque atualizado com sucesso!");
        return "redirect:/estoques";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return estoqueService.buscarPorId(id)
                .map(e -> {
                    model.addAttribute("estoque", e);
                    model.addAttribute("produtos", produtoService.listarTodos());
                    return "estoque/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Estoque não encontrado.");
                    return "redirect:/estoques";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        estoqueService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Registro de estoque excluído com sucesso!");
        return "redirect:/estoques";
    }
}
