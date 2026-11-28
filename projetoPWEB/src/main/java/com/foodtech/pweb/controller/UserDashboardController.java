package com.foodtech.pweb.controller;

import com.foodtech.pweb.service.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Dashboard operacional destinado ao perfil USER (e acessível para pré-visualização por ADMIN).
 */
@Controller
@RequestMapping("/user")
@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
public class UserDashboardController {

    private final ProdutoService produtoService;
    private final PedidoService pedidoService;
    private final CupomDescontoService cupomService;
    private final AvaliacaoService avaliacaoService;
    private final AtendimentoService atendimentoService;

    public UserDashboardController(ProdutoService produtoService, PedidoService pedidoService,
                                   CupomDescontoService cupomService, AvaliacaoService avaliacaoService,
                                   AtendimentoService atendimentoService) {
        this.produtoService = produtoService;
        this.pedidoService = pedidoService;
        this.cupomService = cupomService;
        this.avaliacaoService = avaliacaoService;
        this.atendimentoService = atendimentoService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        var produtos = produtoService.listarTodos();
        var cuponsAtivos = cupomService.listarAtivos();
        var pedidos = pedidoService.listarTodos();
        var avaliacoes = avaliacaoService.listarTodos();

        model.addAttribute("totalProdutos", produtos.size());
        model.addAttribute("totalPedidos", pedidos.size());
        model.addAttribute("totalCuponsAtivos", cuponsAtivos.size());
        model.addAttribute("totalAvaliacoes", avaliacoes.size());
        model.addAttribute("totalAtendimentos", atendimentoService.contar());
        model.addAttribute("produtosDestaque", produtos);
        model.addAttribute("cuponsAtivos", cuponsAtivos);
        model.addAttribute("ultimosPedidos", pedidos);
        return "user/dashboard";
    }
}
