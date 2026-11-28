package com.foodtech.pweb.controller;

import com.foodtech.pweb.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final FoodtechService foodtechService;
    private final EmpresaService empresaService;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;
    private final PedidoService pedidoService;
    private final AssinaturaService assinaturaService;
    private final AtendimentoService atendimentoService;
    private final CupomDescontoService cupomService;

    public HomeController(FoodtechService foodtechService, EmpresaService empresaService,
                          ClienteService clienteService, ProdutoService produtoService,
                          PedidoService pedidoService, AssinaturaService assinaturaService,
                          AtendimentoService atendimentoService, CupomDescontoService cupomService) {
        this.foodtechService = foodtechService;
        this.empresaService = empresaService;
        this.clienteService = clienteService;
        this.produtoService = produtoService;
        this.pedidoService = pedidoService;
        this.assinaturaService = assinaturaService;
        this.atendimentoService = atendimentoService;
        this.cupomService = cupomService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("totalFoodtechs", foodtechService.contar());
        model.addAttribute("totalEmpresas", empresaService.contar());
        model.addAttribute("totalClientes", clienteService.contar());
        model.addAttribute("totalProdutos", produtoService.contar());
        model.addAttribute("totalPedidos", pedidoService.contar());
        model.addAttribute("totalAssinaturas", assinaturaService.contar());
        model.addAttribute("totalAtendimentos", atendimentoService.contar());
        model.addAttribute("totalCupons", cupomService.listarTodos().size());
        model.addAttribute("ultimosPedidos", pedidoService.listarTodos());
        return "index";
    }
}
