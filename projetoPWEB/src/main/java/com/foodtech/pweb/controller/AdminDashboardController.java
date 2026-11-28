package com.foodtech.pweb.controller;

import com.foodtech.pweb.entity.PerfilUsuario;
import com.foodtech.pweb.service.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Dashboard administrativo exclusivo do perfil ADMIN.
 */
@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminDashboardController {

    private final FoodtechService foodtechService;
    private final EmpresaService empresaService;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;
    private final PedidoService pedidoService;
    private final AssinaturaService assinaturaService;
    private final AtendimentoService atendimentoService;
    private final CupomDescontoService cupomService;
    private final UsuarioService usuarioService;

    public AdminDashboardController(FoodtechService foodtechService, EmpresaService empresaService,
                                    ClienteService clienteService, ProdutoService produtoService,
                                    PedidoService pedidoService, AssinaturaService assinaturaService,
                                    AtendimentoService atendimentoService, CupomDescontoService cupomService,
                                    UsuarioService usuarioService) {
        this.foodtechService = foodtechService;
        this.empresaService = empresaService;
        this.clienteService = clienteService;
        this.produtoService = produtoService;
        this.pedidoService = pedidoService;
        this.assinaturaService = assinaturaService;
        this.atendimentoService = atendimentoService;
        this.cupomService = cupomService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalFoodtechs", foodtechService.contar());
        model.addAttribute("totalEmpresas", empresaService.contar());
        model.addAttribute("totalClientes", clienteService.contar());
        model.addAttribute("totalProdutos", produtoService.contar());
        model.addAttribute("totalPedidos", pedidoService.contar());
        model.addAttribute("totalAssinaturas", assinaturaService.contar());
        model.addAttribute("totalAtendimentos", atendimentoService.contar());
        model.addAttribute("totalCupons", cupomService.listarTodos().size());
        model.addAttribute("totalUsuarios", usuarioService.contar());
        model.addAttribute("totalAdmins", usuarioService.contarPorPerfilAtivo(PerfilUsuario.ADMIN));
        model.addAttribute("totalUsersComuns", usuarioService.contarPorPerfilAtivo(PerfilUsuario.USER));
        model.addAttribute("ultimosPedidos", pedidoService.listarTodos());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "admin/dashboard";
    }
}
