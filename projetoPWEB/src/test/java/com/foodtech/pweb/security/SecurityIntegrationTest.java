package com.foodtech.pweb.security;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.logout;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Testes de Integração — Autenticação, Autorização (RBAC) e CSRF")
class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Deve redirecionar usuário não autenticado para /login")
    void deveRedirecionarAnonimoParaLogin() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));

        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    @DisplayName("Deve exibir página de login publicamente")
    void deveExibirPaginaLogin() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("auth/login"))
                .andExpect(content().string(containsString("Entrar na plataforma")));
    }

    @Test
    @DisplayName("Deve autenticar ADMIN com credenciais válidas e redirecionar para /admin/dashboard")
    void deveAutenticarAdminComCredenciaisValidas() throws Exception {
        mockMvc.perform(formLogin("/login").user("admin").password("Admin@123"))
                .andExpect(authenticated().withUsername("admin").withRoles("ADMIN"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/dashboard"));
    }

    @Test
    @DisplayName("Deve autenticar USER com credenciais válidas e redirecionar para /user/dashboard")
    void deveAutenticarUserComCredenciaisValidas() throws Exception {
        mockMvc.perform(formLogin("/login").user("usuario").password("User@123"))
                .andExpect(authenticated().withUsername("usuario").withRoles("USER"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/user/dashboard"));
    }

    @Test
    @DisplayName("Deve permitir login utilizando o e-mail cadastrado")
    void devePermitirLoginPorEmail() throws Exception {
        mockMvc.perform(formLogin("/login").user("admin@foodtech.local").password("Admin@123"))
                .andExpect(authenticated().withUsername("admin").withRoles("ADMIN"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/dashboard"));
    }

    @Test
    @DisplayName("Deve rejeitar login com credenciais inválidas redirecionando para /login?error")
    void deveRejeitarCredenciaisInvalidas() throws Exception {
        mockMvc.perform(formLogin("/login").user("admin").password("SenhaErrada"))
                .andExpect(unauthenticated())
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"));
    }

    @Test
    @DisplayName("Deve realizar logout funcional com CSRF e redirecionar para /login?logout")
    @WithMockUser(username = "usuario", roles = {"USER"})
    void deveRealizarLogoutComSucesso() throws Exception {
        mockMvc.perform(logout("/logout"))
                .andExpect(unauthenticated())
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?logout"));
    }

    @Test
    @DisplayName("Deve bloquear requisições POST sem token CSRF (HTTP 403)")
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void deveBloquearPostSemCsrf() throws Exception {
        mockMvc.perform(post("/logout"))
                .andExpect(status().isForbidden());

        mockMvc.perform(post("/cupons/salvar")
                        .param("codigo", "SEMCSRF")
                        .param("percentualDesconto", "10"))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve autorizar ADMIN a acessar todas as rotas administrativas e operacionais")
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void deveAutorizarAdminNasRotasAdministrativas() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/dashboard"));

        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("admin/dashboard"))
                .andExpect(content().string(containsString("PERFIL ADMINISTRADOR")));

        mockMvc.perform(get("/admin/usuarios")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/usuarios/novo")).andExpect(status().isOk());
        mockMvc.perform(get("/foodtechs")).andExpect(status().isOk());
        mockMvc.perform(get("/empresas")).andExpect(status().isOk());
        mockMvc.perform(get("/clientes")).andExpect(status().isOk());
        mockMvc.perform(get("/financeiro")).andExpect(status().isOk());
        mockMvc.perform(get("/cupons/novo")).andExpect(status().isOk());
        mockMvc.perform(get("/produtos/novo")).andExpect(status().isOk());
    }

    @Test
    @DisplayName("Deve bloquear acesso do perfil USER às rotas administrativas no backend (HTTP 403)")
    @WithMockUser(username = "usuario", roles = {"USER"})
    void deveBloquearUserNasRotasAdministrativas() throws Exception {
        mockMvc.perform(get("/admin/dashboard")).andExpect(status().isForbidden());
        mockMvc.perform(get("/admin/usuarios")).andExpect(status().isForbidden());
        mockMvc.perform(get("/admin/usuarios/novo")).andExpect(status().isForbidden());
        mockMvc.perform(get("/foodtechs")).andExpect(status().isForbidden());
        mockMvc.perform(get("/empresas")).andExpect(status().isForbidden());
        mockMvc.perform(get("/clientes")).andExpect(status().isForbidden());
        mockMvc.perform(get("/financeiro")).andExpect(status().isForbidden());
        mockMvc.perform(get("/logistica")).andExpect(status().isForbidden());
        mockMvc.perform(get("/cupons/novo")).andExpect(status().isForbidden());
        mockMvc.perform(get("/produtos/novo")).andExpect(status().isForbidden());
        mockMvc.perform(get("/pedidos/excluir/1")).andExpect(status().isForbidden());

        mockMvc.perform(post("/cupons/salvar")
                        .with(csrf())
                        .param("codigo", "HACK10")
                        .param("percentualDesconto", "10"))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve autorizar USER nas rotas operacionais permitidas")
    @WithMockUser(username = "usuario", roles = {"USER"})
    void deveAutorizarUserNasRotasPermitidas() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/user/dashboard"));

        mockMvc.perform(get("/user/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("user/dashboard"))
                .andExpect(content().string(containsString("PERFIL USUÁRIO COMUM")));

        mockMvc.perform(get("/produtos")).andExpect(status().isOk());
        mockMvc.perform(get("/cupons")).andExpect(status().isOk());
        mockMvc.perform(get("/pedidos")).andExpect(status().isOk());
        mockMvc.perform(get("/pedidos/novo")).andExpect(status().isOk());
        mockMvc.perform(get("/avaliacoes")).andExpect(status().isOk());
        mockMvc.perform(get("/atendimentos")).andExpect(status().isOk());
        mockMvc.perform(get("/perfil")).andExpect(status().isOk());
    }

    @Test
    @DisplayName("Deve renderizar página dedicada de Acesso Negado (403)")
    @WithMockUser(username = "usuario", roles = {"USER"})
    void deveRenderizarPaginaAcessoNegado() throws Exception {
        mockMvc.perform(get("/acesso-negado"))
                .andExpect(status().isForbidden())
                .andExpect(view().name("error/403"))
                .andExpect(content().string(containsString("HTTP 403")));
    }
}
