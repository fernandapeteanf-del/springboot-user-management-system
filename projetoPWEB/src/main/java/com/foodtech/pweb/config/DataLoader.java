package com.foodtech.pweb.config;

import com.foodtech.pweb.entity.*;
import com.foodtech.pweb.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final FoodtechRepository foodtechRepository;
    private final EmpresaRepository empresaRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    private final EstoqueRepository estoqueRepository;
    private final PlanoAssinaturaRepository planoRepository;
    private final AssinaturaRepository assinaturaRepository;
    private final CupomDescontoRepository cupomRepository;
    private final PedidoRepository pedidoRepository;
    private final ItemPedidoRepository itemPedidoRepository;
    private final HistoricoStatusPedidoRepository historicoRepository;
    private final PagamentoRepository pagamentoRepository;
    private final EntregaRepository entregaRepository;
    private final AtendimentoRepository atendimentoRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final OperacaoLogisticaRepository logisticaRepository;
    private final FinanceiroMensalRepository financeiroRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(FoodtechRepository foodtechRepository, EmpresaRepository empresaRepository,
                      ClienteRepository clienteRepository, ProdutoRepository produtoRepository,
                      EstoqueRepository estoqueRepository, PlanoAssinaturaRepository planoRepository,
                      AssinaturaRepository assinaturaRepository, CupomDescontoRepository cupomRepository,
                      PedidoRepository pedidoRepository, ItemPedidoRepository itemPedidoRepository,
                      HistoricoStatusPedidoRepository historicoRepository, PagamentoRepository pagamentoRepository,
                      EntregaRepository entregaRepository, AtendimentoRepository atendimentoRepository,
                      AvaliacaoRepository avaliacaoRepository, OperacaoLogisticaRepository logisticaRepository,
                      FinanceiroMensalRepository financeiroRepository,
                      UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.foodtechRepository = foodtechRepository;
        this.empresaRepository = empresaRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
        this.estoqueRepository = estoqueRepository;
        this.planoRepository = planoRepository;
        this.assinaturaRepository = assinaturaRepository;
        this.cupomRepository = cupomRepository;
        this.pedidoRepository = pedidoRepository;
        this.itemPedidoRepository = itemPedidoRepository;
        this.historicoRepository = historicoRepository;
        this.pagamentoRepository = pagamentoRepository;
        this.entregaRepository = entregaRepository;
        this.atendimentoRepository = atendimentoRepository;
        this.avaliacaoRepository = avaliacaoRepository;
        this.logisticaRepository = logisticaRepository;
        this.financeiroRepository = financeiroRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        carregarUsuariosIniciais();

        if (foodtechRepository.count() > 0) return;

        // 1. Foodtechs
        Foodtech f1 = new Foodtech(null, "iFood Express", "Delivery de Refeições", "São Paulo", "SP", "Sudeste", 2011, "Grande", new BigDecimal("5000000.00"), "Marketplace B2C");
        Foodtech f2 = new Foodtech(null, "Rappi SuperApp", "Multientregas & Conveniência", "São Paulo", "SP", "Sudeste", 2015, "Grande", new BigDecimal("3500000.00"), "Plataforma On-Demand");
        Foodtech f3 = new Foodtech(null, "Zé Delivery Tech", "Bebidas & Gela Rápido", "Rio de Janeiro", "RJ", "Sudeste", 2016, "Média", new BigDecimal("1800000.00"), "Direct to Consumer");
        foodtechRepository.save(f1);
        foodtechRepository.save(f2);
        foodtechRepository.save(f3);

        // 2. Empresas Fornecedoras
        Empresa e1 = new Empresa(null, "Pizzaria Bella Napoli", "São Paulo", "SP", "Sudeste", "Ativa");
        Empresa e2 = new Empresa(null, "Burger Station Artesanal", "Campinas", "SP", "Sudeste", "Ativa");
        Empresa e3 = new Empresa(null, "Sushiya Japonese Fusion", "Rio de Janeiro", "RJ", "Sudeste", "Ativa");
        Empresa e4 = new Empresa(null, "Veggie Green Orgânicos", "Curitiba", "PR", "Sul", "Ativa");
        empresaRepository.save(e1);
        empresaRepository.save(e2);
        empresaRepository.save(e3);
        empresaRepository.save(e4);

        // 3. Clientes
        Cliente c1 = new Cliente(null, "Ana Clara Souza", "São Paulo", "SP", "Sudeste", "25-34", "R$ 5.000 - R$ 8.000", "Pessoa Física", "Google Ads", LocalDateTime.now().minusMonths(6), "Ativo", 0.08f, "Premium");
        Cliente c2 = new Cliente(null, "Marcos Vinicius Santos", "Campinas", "SP", "Sudeste", "35-44", "R$ 8.000 - R$ 12.000", "Pessoa Física", "Indicação", LocalDateTime.now().minusMonths(12), "Ativo", 0.15f, "Comum");
        Cliente c3 = new Cliente(null, "TechCorp Soluções LTDA", "Rio de Janeiro", "RJ", "Sudeste", "N/A", "R$ 30.000+", "Empresa", "B2B Outbound", LocalDateTime.now().minusMonths(3), "Ativo", 0.05f, "VIP");
        Cliente c4 = new Cliente(null, "Juliana Ribeiro Lima", "Curitiba", "PR", "Sul", "18-24", "R$ 2.000 - R$ 4.000", "Pessoa Física", "Instagram", LocalDateTime.now().minusMonths(1), "Ativo", 0.22f, "Comum");
        clienteRepository.save(c1);
        clienteRepository.save(c2);
        clienteRepository.save(c3);
        clienteRepository.save(c4);

        // 4. Produtos e Estoque
        Produto p1 = new Produto(null, "Pizza Margherita Especial", "Pizzas", new BigDecimal("58.90"), 850, new BigDecimal("4.85"), 340, new BigDecimal("0.35"), "2024-05", e1, f1);
        Produto p2 = new Produto(null, "Smash Burger Duplo Cheddar", "Hambúrgueres", new BigDecimal("36.50"), 720, new BigDecimal("4.70"), 520, new BigDecimal("0.40"), "2024-05", e2, f1);
        Produto p3 = new Produto(null, "Combo Salmão Supreme 20 Peças", "Japonesa", new BigDecimal("79.90"), 520, new BigDecimal("4.92"), 210, new BigDecimal("0.32"), "2024-05", e3, f2);
        Produto p4 = new Produto(null, "Bowl Vegano Proteico", "Saudável", new BigDecimal("42.00"), 410, new BigDecimal("4.60"), 180, new BigDecimal("0.45"), "2024-05", e4, f2);
        produtoRepository.save(p1);
        produtoRepository.save(p2);
        produtoRepository.save(p3);
        produtoRepository.save(p4);

        Estoque est1 = new Estoque(null, "Disponível", 120, 5, LocalDateTime.now(), p1);
        Estoque est2 = new Estoque(null, "Disponível", 200, 12, LocalDateTime.now(), p2);
        Estoque est3 = new Estoque(null, "Baixo Estoque", 15, 2, LocalDateTime.now(), p3);
        Estoque est4 = new Estoque(null, "Disponível", 80, 0, LocalDateTime.now(), p4);
        estoqueRepository.save(est1);
        estoqueRepository.save(est2);
        estoqueRepository.save(est3);
        estoqueRepository.save(est4);

        // 5. Cupons de Desconto (Entidade Periférica)
        CupomDesconto cupom1 = new CupomDesconto(null, "PRIMEIRACOMPRA", "15% de desconto para novos usuários", new BigDecimal("15.00"), new BigDecimal("40.00"), LocalDate.now().plusMonths(3), true, f1);
        CupomDesconto cupom2 = new CupomDesconto(null, "FOOD10", "R$ 10 de desconto em pedidos acima de R$ 60", new BigDecimal("10.00"), new BigDecimal("60.00"), LocalDate.now().plusMonths(2), true, f1);
        CupomDesconto cupom3 = new CupomDesconto(null, "FRETEVIP", "Desconto especial em taxas de entrega", new BigDecimal("12.00"), new BigDecimal("50.00"), LocalDate.now().plusMonths(1), true, f2);
        cupomRepository.save(cupom1);
        cupomRepository.save(cupom2);
        cupomRepository.save(cupom3);

        // 6. Planos de Assinatura
        PlanoAssinatura plano1 = new PlanoAssinatura(null, "Clube iFood Plus", "Mensal", "Premium", new BigDecimal("19.90"), true, f1);
        PlanoAssinatura plano2 = new PlanoAssinatura(null, "Rappi Prime Pro", "Mensal", "Premium", new BigDecimal("29.90"), true, f2);
        PlanoAssinatura plano3 = new PlanoAssinatura(null, "Plano Corporativo Prime", "Anual", "Corporativo", new BigDecimal("299.00"), true, f1);
        planoRepository.save(plano1);
        planoRepository.save(plano2);
        planoRepository.save(plano3);

        // 7. Assinaturas
        Assinatura ass1 = new Assinatura(null, LocalDate.now().minusMonths(5), new BigDecimal("19.90"), "Ativa", 5, false, new BigDecimal("0.920"), LocalDate.now().plusMonths(7), null, LocalDate.now().minusMonths(5), c1, f1, plano1);
        Assinatura ass2 = new Assinatura(null, LocalDate.now().minusMonths(2), new BigDecimal("29.90"), "Ativa", 2, false, new BigDecimal("0.850"), LocalDate.now().plusMonths(10), null, LocalDate.now().minusMonths(2), c2, f2, plano2);
        assinaturaRepository.save(ass1);
        assinaturaRepository.save(ass2);

        // 8. Pedidos e Itens
        Pedido ped1 = new Pedido(null, LocalDateTime.now().minusHours(3), new BigDecimal("95.40"), new BigDecimal("10.00"), new BigDecimal("6.50"), "Entregue", new BigDecimal("0.880"), c1, f1);
        ped1.setCupom(cupom2);
        pedidoRepository.save(ped1);

        ItemPedido item1 = new ItemPedido(null, 1, new BigDecimal("58.90"), new BigDecimal("58.90"), ped1, p1);
        ItemPedido item2 = new ItemPedido(null, 1, new BigDecimal("36.50"), new BigDecimal("36.50"), ped1, p2);
        itemPedidoRepository.save(item1);
        itemPedidoRepository.save(item2);

        HistoricoStatusPedido h1 = new HistoricoStatusPedido(null, "Pendente", "Confirmado", LocalDateTime.now().minusHours(3), "Pagamento aprovado", "Gateway Pagamento", ped1);
        HistoricoStatusPedido h2 = new HistoricoStatusPedido(null, "Confirmado", "Em Preparo", LocalDateTime.now().minusHours(2).minusMinutes(40), "Cozinha iniciou produção", "Cozinha Bella Napoli", ped1);
        HistoricoStatusPedido h3 = new HistoricoStatusPedido(null, "Em Preparo", "Em Entrega", LocalDateTime.now().minusHours(2).minusMinutes(10), "Retirado pelo entregador", "Operação Logística", ped1);
        HistoricoStatusPedido h4 = new HistoricoStatusPedido(null, "Em Entrega", "Entregue", LocalDateTime.now().minusHours(1).minusMinutes(35), "Entrega confirmada no destino", "Entregador App", ped1);
        historicoRepository.save(h1);
        historicoRepository.save(h2);
        historicoRepository.save(h3);
        historicoRepository.save(h4);

        Pagamento pag1 = new Pagamento(null, "PIX", new BigDecimal("95.40"), "Aprovado", LocalDateTime.now().minusHours(3), LocalDateTime.now().minusHours(3), "PIX-BR-998877665544", ped1);
        pagamentoRepository.save(pag1);

        Entrega ent1 = new Entrega(null, "Entregue", LocalDateTime.now().minusHours(2), LocalDateTime.now().minusHours(2).minusMinutes(10), LocalDateTime.now().minusHours(1).minusMinutes(35), new BigDecimal("35.00"), new BigDecimal("32.50"), ped1, e1);
        entregaRepository.save(ent1);

        Avaliacao av1 = new Avaliacao(null, 5, LocalDateTime.now().minusHours(1), "Pizza quentinha e chegou bem rápido! Excelente qualidade.", ped1, c1);
        avaliacaoRepository.save(av1);

        // 9. Atendimento e Satisfação
        Atendimento at1 = new Atendimento(null, LocalDate.now().minusDays(1), "Chat", "Dúvida sobre cupom promocional", new BigDecimal("4.50"), true, 9, "Promotor", c1, f1);
        at1.setPedido(ped1);
        atendimentoRepository.save(at1);

        // 10. Operações Logísticas
        OperacaoLogistica log1 = new OperacaoLogistica(null, LocalDate.now().minusDays(1), "Moto", 420, new BigDecimal("8.75"), new BigDecimal("27.40"), new BigDecimal("4.82"), new BigDecimal("94.50"), f1);
        OperacaoLogistica log2 = new OperacaoLogistica(null, LocalDate.now().minusDays(1), "Bicicleta", 115, new BigDecimal("5.20"), new BigDecimal("18.30"), new BigDecimal("4.75"), new BigDecimal("91.20"), f1);
        logisticaRepository.save(log1);
        logisticaRepository.save(log2);

        // 11. Financeiro Mensal
        FinanceiroMensal fin1 = new FinanceiroMensal(null, LocalDate.now().withDayOfMonth(1).minusMonths(1), 14500, new BigDecimal("850000.00"), new BigDecimal("120000.00"), new BigDecimal("95000.00"), new BigDecimal("420000.00"), new BigDecimal("42.50"), new BigDecimal("380.00"), new BigDecimal("4.20"), new BigDecimal("645000.00"), f1);
        financeiroRepository.save(fin1);
    }

    private void carregarUsuariosIniciais() {
        if (usuarioRepository.count() > 0) return;

        // Credenciais fictícias de demonstração (criptografadas com BCrypt)
        Usuario admin = new Usuario(
                null,
                "Administrador Foodtech",
                "admin",
                "admin@foodtech.local",
                passwordEncoder.encode("Admin@123"),
                PerfilUsuario.ADMIN,
                true
        );

        Usuario user = new Usuario(
                null,
                "Usuário Demonstração",
                "usuario",
                "usuario@foodtech.local",
                passwordEncoder.encode("User@123"),
                PerfilUsuario.USER,
                true
        );

        Usuario operadora = new Usuario(
                null,
                "Ana Clara Souza",
                "ana.cliente",
                "ana.souza@foodtech.local",
                passwordEncoder.encode("User@123"),
                PerfilUsuario.USER,
                true
        );

        usuarioRepository.save(admin);
        usuarioRepository.save(user);
        usuarioRepository.save(operadora);
    }
}
