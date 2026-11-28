package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.Produto;
import com.foodtech.pweb.service.EmpresaService;
import com.foodtech.pweb.service.FoodtechService;
import com.foodtech.pweb.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;
    private final EmpresaService empresaService;
    private final FoodtechService foodtechService;

    public ProdutoController(ProdutoService produtoService, EmpresaService empresaService, FoodtechService foodtechService) {
        this.produtoService = produtoService;
        this.empresaService = empresaService;
        this.foodtechService = foodtechService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("produtos", produtoService.listarTodos());
        return "produto/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("produto", new Produto());
        carregarCombos(model);
        return "produto/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("produto") Produto produto,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            carregarCombos(model);
            return "produto/form";
        }
        produtoService.salvar(produto);
        redirectAttributes.addFlashAttribute("sucesso", "Produto salvo com sucesso!");
        return "redirect:/produtos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return produtoService.buscarPorId(id)
                .map(p -> {
                    model.addAttribute("produto", p);
                    carregarCombos(model);
                    return "produto/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("erro", "Produto não encontrado.");
                    return "redirect:/produtos";
                });
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            produtoService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Produto excluído com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o Produto: vinculado a pedidos existentes.");
        }
        return "redirect:/produtos";
    }

    private void carregarCombos(Model model) {
        model.addAttribute("empresas", empresaService.listarTodos());
        model.addAttribute("foodtechs", foodtechService.listarTodos());
    }
}
