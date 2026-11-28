# Projeto Web Development (PWEB) — Foodtech Full Stack com Spring Boot & Spring Security

> Consulte também o [README.md principal na raiz do repositório](../README.md) para visualizar as capturas de tela em `../evidencias/` e a documentação completa de execução e avaliação.

## Resumo Rápido de Execução

```bash
# Executar a aplicação (a partir de projetoPWEB/)
./mvnw spring-boot:run          # Linux/macOS
.\mvnw.cmd spring-boot:run      # Windows

# Executar todos os testes automatizados (29 testes)
./mvnw test                     # Linux/macOS
.\mvnw.cmd test                 # Windows
```

- **URL da Aplicação:** [http://localhost:8080](http://localhost:8080)
- **Usuário ADMIN (demonstração):** `admin` / `Admin@123` (redireciona para `/admin/dashboard`)
- **Usuário USER (demonstração):** `usuario` / `User@123` (redireciona para `/user/dashboard`)
- **Console H2 (exclusivo ADMIN):** [http://localhost:8080/h2-console](http://localhost:8080/h2-console) (`jdbc:h2:mem:foodtechdb`, usuário `sa`, senha vazia)

## Principais Componentes Implementados

- **Segurança (`Spring Security 6`):** Autenticação JPA (`CustomUserDetailsService`), criptografia **BCrypt**, autorização baseada em perfis (`ROLE_ADMIN` e `ROLE_USER`) no servidor (`SecurityConfig` + `@PreAuthorize`), proteção **CSRF** ativa e logout seguro via `POST /logout`.
- **Interface (`Thymeleaf` + `Bootstrap 5`):** Login integrado, dashboards distintos para `ADMIN` e `USER`, identificação visual do usuário autenticado na navbar, renderização condicional com `sec:authorize`, gestão administrativa de usuários, perfil próprio com alteração de senha e páginas de erro **403** e **404**.
- **Persistência (`Spring Data JPA` + `H2`):** 19 entidades persistentes (`Usuario` + 18 entidades do domínio Foodtech), validações com Jakarta Bean Validation e carga inicial automática (`DataLoader`).
- **Testes (`JUnit 5`, `Mockito`, `MockMvc`, `Spring Security Test`):** 29 testes automatizados cobrindo autenticação, autorização RBAC, CSRF, serviços de negócio, persistência JPA e validação de formulários.
