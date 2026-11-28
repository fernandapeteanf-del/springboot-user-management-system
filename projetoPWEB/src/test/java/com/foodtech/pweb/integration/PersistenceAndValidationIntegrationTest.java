package com.foodtech.pweb.integration;

import com.foodtech.pweb.entity.Cliente;
import com.foodtech.pweb.entity.Foodtech;
import com.foodtech.pweb.entity.PerfilUsuario;
import com.foodtech.pweb.entity.Usuario;
import com.foodtech.pweb.repository.ClienteRepository;
import com.foodtech.pweb.repository.CupomDescontoRepository;
import com.foodtech.pweb.repository.FoodtechRepository;
import com.foodtech.pweb.repository.PedidoRepository;
import com.foodtech.pweb.repository.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@DisplayName("Testes de Integração — Persistência JPA, Validação de Formulários e Controllers")
class PersistenceAndValidationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CupomDescontoRepository cupomRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private FoodtechRepository foodtechRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    @DisplayName("Deve carregar usuários iniciais no banco com senhas criptografadas em BCrypt")
    void deveCarregarUsuariosIniciaisComBcrypt() {
        Usuario admin = usuarioRepository.findByUsernameIgnoreCase("admin").orElseThrow();
        Usuario user = usuarioRepository.findByUsernameIgnoreCase("usuario").orElseThrow();

        assertEquals(PerfilUsuario.ADMIN, admin.getPerfil());
        assertEquals(PerfilUsuario.USER, user.getPerfil());
        assertNotEquals("Admin@123", admin.getSenha());
        assertTrue(admin.getSenha().startsWith("$2"));
        assertTrue(passwordEncoder.matches("Admin@123", admin.getSenha()));
        assertTrue(passwordEncoder.matches("User@123", user.getSenha()));
    }

    @Test
    @DisplayName("ADMIN deve conseguir persistir novo usuário com validação e senha criptografada")
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void devePersistirNovoUsuarioViaControllerAdmin() throws Exception {
        mockMvc.perform(post("/admin/usuarios/salvar")
                        .with(csrf())
                        .param("nomeCompleto", "Carlos Henrique Silva")
                        .param("username", "carlos.silva")
                        .param("email", "carlos.silva@foodtech.local")
                        .param("senha", "Teste@2026")
                        .param("perfil", "USER")
                        .param("ativo", "true"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/usuarios"))
                .andExpect(flash().attributeExists("sucesso"));

        Usuario salvo = usuarioRepository.findByUsernameIgnoreCase("carlos.silva").orElseThrow();
        assertEquals("Carlos Henrique Silva", salvo.getNomeCompleto());
        assertTrue(passwordEncoder.matches("Teste@2026", salvo.getSenha()));
    }

    @Test
    @DisplayName("Deve rejeitar formulário de usuário inválido retornando erros de validação sem persistir")
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void deveValidarFormularioUsuarioInvalido() throws Exception {
        long antes = usuarioRepository.count();

        mockMvc.perform(post("/admin/usuarios/salvar")
                        .with(csrf())
                        .param("nomeCompleto", "Ab")
                        .param("username", "nome invalido com espaco")
                        .param("email", "email-invalido")
                        .param("senha", "123")
                        .param("perfil", "USER"))
                .andExpect(status().isOk())
                .andExpect(view().name("admin/usuarios/form"))
                .andExpect(model().attributeHasFieldErrors("usuarioForm", "nomeCompleto", "username", "email", "senha"));

        assertEquals(antes, usuarioRepository.count());
    }

    @Test
    @DisplayName("ADMIN deve persistir cupom válido e rejeitar cupom com dados inválidos")
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void devePersistirEValidarCupomDesconto() throws Exception {
        // Caso inválido: código vazio e percentual > 100
        mockMvc.perform(post("/cupons/salvar")
                        .with(csrf())
                        .param("codigo", "")
                        .param("percentualDesconto", "150.00")
                        .param("ativo", "true"))
                .andExpect(status().isOk())
                .andExpect(view().name("cupomdesconto/form"))
                .andExpect(model().attributeHasFieldErrors("cupom", "codigo", "percentualDesconto"));

        // Caso válido
        mockMvc.perform(post("/cupons/salvar")
                        .with(csrf())
                        .param("codigo", "pweb20")
                        .param("descricao", "Cupom de teste integrado")
                        .param("percentualDesconto", "20.00")
                        .param("valorMinimoPedido", "35.00")
                        .param("ativo", "true"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cupons"));

        assertTrue(cupomRepository.findByCodigo("PWEB20").isPresent());
    }

    @Test
    @DisplayName("USER deve conseguir criar e persistir pedido válido e atualizar próprio perfil")
    @WithMockUser(username = "usuario", roles = {"USER"})
    void devePermitirUserCriarPedidoEAtualizarPerfil() throws Exception {
        Cliente cliente = clienteRepository.findAll().get(0);
        Foodtech foodtech = foodtechRepository.findAll().get(0);
        long pedidosAntes = pedidoRepository.count();

        mockMvc.perform(post("/pedidos/salvar")
                        .with(csrf())
                        .param("cliente", cliente.getId().toString())
                        .param("foodtech", foodtech.getId().toString())
                        .param("statusPedido", "Pendente")
                        .param("taxaEntrega", "5.00")
                        .param("desconto", "0.00")
                        .param("total", "79.90"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/pedidos"))
                .andExpect(flash().attributeExists("sucesso"));

        assertEquals(pedidosAntes + 1, pedidoRepository.count());

        // Atualizar dados do próprio perfil
        mockMvc.perform(post("/perfil/atualizar")
                        .with(csrf())
                        .param("nomeCompleto", "Usuário Comum Atualizado")
                        .param("email", "usuario@foodtech.local"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/perfil"))
                .andExpect(flash().attributeExists("sucesso"));

        Usuario atualizado = usuarioRepository.findByUsernameIgnoreCase("usuario").orElseThrow();
        assertEquals("Usuário Comum Atualizado", atualizado.getNomeCompleto());
    }

    @Test
    @DisplayName("Deve tratar rota inexistente com HTTP 404 para usuário autenticado")
    @WithMockUser(username = "usuario", roles = {"USER"})
    void deveRetornar404ParaRotaInexistente() throws Exception {
        mockMvc.perform(get("/rota-que-nao-existe-pweb"))
                .andExpect(status().isNotFound());
    }
}
