package com.foodtech.pweb.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuração central de autenticação, autorização por perfis (ADMIN e USER),
 * proteção CSRF, criptografia BCrypt e redirecionamentos de login/logout/erro 403.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final CustomAuthenticationSuccessHandler successHandler;

    public SecurityConfig(CustomAuthenticationSuccessHandler successHandler) {
        this.successHandler = successHandler;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Proteção CSRF ativa por padrão; exceção restrita ao console H2 (protegido para ADMIN)
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
            )
            // Permite iframe apenas da mesma origem para o H2 Console
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            )
            .authorizeHttpRequests(auth -> auth
                // Recursos públicos e página de login
                .requestMatchers(
                    "/login",
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/webjars/**",
                    "/acesso-negado",
                    "/error"
                ).permitAll()

                // Rotas exclusivas do perfil ADMIN (aplicadas estritamente no backend)
                .requestMatchers(
                    "/admin/**",
                    "/h2-console/**",
                    "/foodtechs/**",
                    "/empresas/**",
                    "/clientes/**",
                    "/estoques/**",
                    "/financeiro/**",
                    "/logistica/**",
                    "/planos-assinatura/**",
                    "/pagamentos/**",
                    "/reembolsos/**",
                    "/produtos/novo",
                    "/produtos/salvar",
                    "/produtos/editar/**",
                    "/produtos/excluir/**",
                    "/cupons/novo",
                    "/cupons/salvar",
                    "/cupons/editar/**",
                    "/cupons/excluir/**",
                    "/entregas/novo",
                    "/entregas/salvar",
                    "/entregas/editar/**",
                    "/entregas/excluir/**",
                    "/pedidos/excluir/**",
                    "/pedidos/*/status",
                    "/assinaturas/excluir/**",
                    "/atendimentos/excluir/**",
                    "/avaliacoes/excluir/**"
                ).hasRole("ADMIN")

                // Rotas operacionais acessíveis a ADMIN e USER autenticados
                .requestMatchers(
                    "/",
                    "/dashboard",
                    "/user/**",
                    "/perfil/**",
                    "/produtos",
                    "/cupons",
                    "/entregas",
                    "/historico-status/**",
                    "/pedidos/**",
                    "/itens-pedido/**",
                    "/avaliacoes/**",
                    "/atendimentos/**",
                    "/assinaturas/**"
                ).hasAnyRole("ADMIN", "USER")

                // Qualquer outra rota exige autenticação
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .successHandler(successHandler)
                .failureUrl("/login?error")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .clearAuthentication(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            .exceptionHandling(ex -> ex
                .accessDeniedPage("/acesso-negado")
            );

        return http.build();
    }
}
