# Foodtech PWEB — Sistema Web Integrado com Spring Boot & Spring Security

Sistema web completo, funcional e integrado desenvolvido em **Java** com **Spring Boot 3**, **Spring MVC**, **Spring Security 6**, **Thymeleaf**, **Spring Data JPA**, **Bootstrap 5** e **H2 Database**, projetado sob o padrão arquitetural **MVC em camadas** com autenticação segura, controle de acesso baseado em perfis (**RBAC: `ADMIN` e `USER`**), validação de formulários, tratamento de erros HTTP e testes automatizados.

---

## 1. Descrição e Objetivo do Sistema

O **Foodtech PWEB** é uma plataforma de gestão integrada para o ecossistema de foodtechs e delivery gastronômico. O sistema permite gerenciar plataformas intermediadoras, empresas parceiras (restaurantes), clientes, catálogo de produtos, estoque, pedidos e seus itens, histórico de status, cupons de desconto, pagamentos, reembolsos, entregas, operações logísticas, demonstrativos financeiros mensais, planos de assinatura, atendimentos (NPS), avaliações e **controle de contas de usuários com autenticação e autorização por perfis**.

O objetivo principal é entregar uma aplicação web real, persistente, responsiva, segura no backend e pronta para execução independente e avaliação acadêmica.

---

## 2. Tecnologias Utilizadas

| Camada | Tecnologia |
| --- | --- |
| Linguagem | **Java 17+** (compilado com target Java 17; testado em JDK 21) |
| Framework Principal | **Spring Boot 3.5.7** |
| Arquitetura Web | **Spring MVC** |
| Segurança | **Spring Security 6** (`BCryptPasswordEncoder`, CSRF, `SecurityFilterChain`, `@EnableMethodSecurity`) |
| Motor de Templates | **Thymeleaf** + **Thymeleaf Extras Spring Security 6** (`sec:authorize`) |
| Persistência | **Spring Data JPA** + **Hibernate ORM** |
| Validação | **Jakarta Bean Validation** (`spring-boot-starter-validation`) |
| Banco de Dados | **H2 Database** (padrão pronto para execução imediata) com suporte documentado para **MySQL** |
| Interface & Responsividade | **HTML5**, **CSS3 customizado**, **Bootstrap 5.3** e **Bootstrap Icons** |
| Build & Dependências | **Maven** (com Maven Wrapper `mvnw` / `mvnw.cmd`) |
| Testes Automatizados | **JUnit 5**, **Mockito**, **Spring Boot Test**, **MockMvc** e **Spring Security Test** |

---

## 3. Arquitetura e Organização das Pastas

A aplicação segue rigorosamente a separação de responsabilidades do padrão **MVC em camadas**, mantendo regras de negócio nos **Services** e delegando apenas roteamento, validação de entrada e seleção de views aos **Controllers**:

```text
projetoPWEB-1/
├── README.md                                  # Documentação completa do projeto
├── .gitignore                                 # Arquivos ignorados pelo Git
├── evidencias/                                # Capturas de tela comprovando o funcionamento
│   ├── 01-tela-login.png
│   ├── 02-dashboard-admin.png
│   ├── 03-dashboard-user.png
│   ├── 04-acesso-negado-403.png
│   ├── 05-funcionalidade-gestao-usuarios.png
│   ├── 06-funcionalidade-pedidos.png
│   └── 07-layout-responsivo-mobile.png
└── projetoPWEB/
    ├── pom.xml                                # Dependências e plugins Maven
    ├── mvnw / mvnw.cmd / .mvn/                # Maven Wrapper
    └── src/
        ├── main/
        │   ├── java/com/foodtech/pweb/
        │   │   ├── ProjetoPwebApplication.java
        │   │   ├── config/                    # SecurityConfig, CustomAuthenticationSuccessHandler, DataLoader
        │   │   ├── controller/                # AuthController, HomeController, AdminDashboardController,
        │   │   │                              # UserDashboardController, AdminUsuarioController, PerfilController,
        │   │   │                              # CustomErrorController, GlobalModelAttributes + 18 controllers de domínio
        │   │   ├── dto/                       # UsuarioFormDTO, PerfilFormDTO, AlterarSenhaDTO
        │   │   ├── entity/                    # Usuario, PerfilUsuario + 18 entidades JPA de domínio
        │   │   ├── repository/                # UsuarioRepository + 18 repositórios Spring Data JPA
        │   │   └── service/                   # UsuarioService, CustomUserDetailsService + 18 services de domínio
        │   └── resources/
        │       ├── application.properties     # Configurações do Spring Boot, H2, JPA, Thymeleaf e erros
        │       ├── static/
        │       │   ├── css/custom.css         # Identidade visual e responsividade desktop/tablet/mobile
        │       │   └── js/main.js             # Confirmações e auto-dismiss de alertas
        │       └── templates/
        │           ├── layout/base.html       # Layout base, navbar condicional por perfil e logout CSRF
        │           ├── auth/login.html        # Página de login integrada ao Spring Security
        │           ├── admin/                 # Dashboard do ADMIN e CRUD de usuários
        │           ├── user/                  # Dashboard dedicado do USER
        │           ├── perfil/                # Perfil próprio e alteração de senha
        │           ├── error/                 # Páginas customizadas 403.html, 404.html e erro.html
        │           └── [18 módulos CRUD]/     # Templates Thymeleaf integrados aos controllers
        └── test/
            └── java/com/foodtech/pweb/
                ├── security/SecurityIntegrationTest.java
                ├── integration/PersistenceAndValidationIntegrationTest.java
                └── service/
                    ├── UsuarioServiceTest.java
                    └── DomainServicesTest.java
```

---

## 4. Pré-requisitos para Execução

- **Java JDK 17 ou superior** instalado e configurado no `PATH` (ou via variável `JAVA_HOME`).
- **Git** (para clonagem do repositório).
- **Conexão com a internet** na primeira execução para download das dependências Maven (caso ainda não estejam no cache `~/.m2`) e carregamento do Bootstrap 5 via CDN.

*(Não é necessário instalar Maven separadamente, pois o projeto inclui o Maven Wrapper `mvnw` / `mvnw.cmd`.)*

---

## 5. Instalação, Configuração e Banco de Dados

### 5.1 Clonar o repositório

```bash
git clone https://github.com/fernandapeteanf-del/springboot-user-management-system.git
cd springboot-user-management-system/projetoPWEB
```

### 5.2 Configuração do Banco de Dados (H2 — Padrão)

O projeto já vem pré-configurado com **H2 em memória** em `projetoPWEB/src/main/resources/application.properties`, permitindo execução imediata sem instalação de banco externo:

```properties
spring.datasource.url=jdbc:h2:mem:foodtechdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE;MODE=PostgreSQL
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

Ao iniciar, a classe `DataLoader` popula automaticamente o banco com dados iniciais realistas (foodtechs, restaurantes, clientes, produtos, estoque, cupons, pedidos, pagamentos, entregas, logística, financeiro e **usuários de demonstração com senhas criptografadas em BCrypt**).

O console web do H2 pode ser acessado exclusivamente por usuários `ADMIN` em:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:foodtechdb` | Usuário: `sa` | Senha: *(em branco)*

### 5.3 Configuração Opcional para MySQL

Caso deseje utilizar **MySQL** em vez de H2:
1. Descomente a dependência `mysql-connector-j` em `projetoPWEB/pom.xml`.
2. Crie o banco `foodtechdb` no MySQL e ajuste `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/foodtechdb?useSSL=false&serverTimezone=America/Sao_Paulo
   spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha
   spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
   ```

---

## 6. Como Executar a Aplicação

A partir da pasta `projetoPWEB/`:

- **Windows (PowerShell / CMD):**
  ```cmd
  .\mvnw.cmd spring-boot:run
  ```
- **Linux / macOS:**
  ```bash
  ./mvnw spring-boot:run
  ```

Ou gerando e executando o JAR empacotado:

```bash
./mvnw package -DskipTests
java -jar target/projetoPWEB-0.0.1-SNAPSHOT.jar
```

Após a inicialização, acesse no navegador:
- **Aplicação Web:** [http://localhost:8080](http://localhost:8080) *(redireciona automaticamente para `/login` quando não autenticado)*.

---

## 7. Como Executar os Testes Automatizados

A partir da pasta `projetoPWEB/`:

- **Windows:**
  ```cmd
  .\mvnw.cmd test
  ```
- **Linux / macOS:**
  ```bash
  ./mvnw test
  ```

### Cobertura da Suíte de Testes (29 testes — 100% aprovados)

- **`SecurityIntegrationTest` (12 testes):** redirecionamento de anônimos para `/login`, login válido de `ADMIN` e `USER` (inclusive por e-mail), redirecionamento pós-login por perfil, rejeição de credenciais inválidas (`/login?error`), logout com CSRF (`/login?logout`), bloqueio de `POST` sem CSRF (`403`), autorização completa do `ADMIN`, bloqueio no backend (`403`) do `USER` em rotas administrativas, acesso permitido do `USER` às rotas operacionais e página dedicada de acesso negado (`/acesso-negado`).
- **`PersistenceAndValidationIntegrationTest` (6 testes):** verificação de hashes BCrypt na carga inicial, persistência real de novos usuários, cupons e pedidos no H2, rejeição de formulários inválidos via Jakarta Bean Validation sem persistir dados corrompidos, atualização de perfil próprio e resposta `404` para rotas inexistentes.
- **`UsuarioServiceTest` (7 testes unitários com Mockito):** criação com BCrypt, unicidade de login e e-mail, proteção contra autoexclusão, proteção contra remoção do último administrador ativo e validação de alteração de senha.
- **`DomainServicesTest` (4 testes unitários com Mockito):** normalização e unicidade de cupons de desconto, cálculo de desconto em pedidos e geração automática do histórico de status.

---

## 8. Credenciais de Demonstração

> As credenciais abaixo são **fictícias e exclusivas para demonstração/avaliação acadêmica**. Todas as senhas são armazenadas no banco exclusivamente como hash **BCrypt**.

| Perfil | Login (`username`) | E-mail | Senha de Demonstração | Redirecionamento Pós-Login |
| --- | --- | --- | --- | --- |
| **ADMIN** (`ROLE_ADMIN`) | `admin` | `admin@foodtech.local` | `Admin@123` | `/admin/dashboard` |
| **USER** (`ROLE_USER`) | `usuario` | `usuario@foodtech.local` | `User@123` | `/user/dashboard` |
| **USER** (`ROLE_USER`) | `ana.cliente` | `ana.souza@foodtech.local` | `User@123` | `/user/dashboard` |

---

## 9. Perfis de Acesso e Permissões (Segurança no Backend)

Todas as restrições são aplicadas diretamente no servidor em `SecurityConfig` (`SecurityFilterChain`) e via `@PreAuthorize`, além de refletidas dinamicamente na interface com `sec:authorize`:

### Perfil `ADMIN` (`ROLE_ADMIN`)
- Acesso completo ao **Painel Administrativo** (`/admin/dashboard`).
- **Gestão de Usuários e Perfis** (`/admin/usuarios/**`): criar, editar, ativar/desativar e excluir contas (com proteção contra autoexclusão e proteção do último administrador ativo).
- Acesso irrestrito aos módulos estruturais e financeiros: `/foodtechs/**`, `/empresas/**`, `/clientes/**`, `/estoques/**`, `/financeiro/**`, `/logistica/**`, `/planos-assinatura/**`, `/pagamentos/**`, `/reembolsos/**` e `/h2-console/**`.
- Permissão de escrita/exclusão em catálogo de produtos (`/produtos/novo`, `editar`, `excluir`), cupons (`/cupons/novo`, `editar`, `excluir`), entregas, alteração de status de pedidos (`/pedidos/{id}/status`) e exclusões em geral.

### Perfil `USER` (`ROLE_USER`)
- Acesso ao **Painel do Usuário** (`/user/dashboard`) com resumo operacional, cupons disponíveis, cardápio em destaque e pedidos recentes.
- Consulta ao catálogo de produtos (`GET /produtos`), cupons ativos (`GET /cupons`) e rastreio de entregas (`GET /entregas`).
- Operações permitidas: criação e acompanhamento de pedidos (`/pedidos`, `/pedidos/novo`, `/pedidos/salvar`, `/pedidos/{id}`, `/itens-pedido/**`, `/historico-status/**`), registro de avaliações (`/avaliacoes`), abertura de atendimentos (`/atendimentos`), assinaturas (`/assinaturas`) e gestão do próprio perfil/senha (`/perfil/**`).
- **Bloqueio rigoroso (HTTP 403 — Acesso Negado)** ao tentar acessar qualquer rota administrativa (`/admin/**`, `/foodtechs/**`, `/empresas/**`, `/clientes/**`, `/financeiro/**`, `/cupons/novo`, `/produtos/novo`, exclusões, etc.).

---

## 10. Principais Funcionalidades Implementadas

- **Autenticação e Sessão:** Login por username ou e-mail com BCrypt, redirecionamento inteligente por perfil, logout via `POST /logout` com proteção CSRF e invalidação de sessão/cookies.
- **Gestão Administrativa de Usuários:** CRUD completo com DTOs, validações de unicidade, alternância de status ativo/inativo e regras de segurança de domínio.
- **Meu Perfil e Troca de Senha:** Autoatendimento para qualquer usuário autenticado atualizar nome/e-mail e alterar a própria senha mediante confirmação da senha atual.
- **Módulos Integrados Foodtech:** 18 entidades JPA relacionadas (Foodtech, Empresa, Cliente, Produto, Estoque, CupomDesconto, Pedido, ItemPedido, HistoricoStatusPedido, Pagamento, Reembolso, Entrega, OperacaoLogistica, FinanceiroMensal, PlanoAssinatura, Assinatura, Atendimento e Avaliacao) integradas com Thymeleaf.
- **Validação e Feedback:** Jakarta Bean Validation (`@Valid` + `BindingResult`) exibindo mensagens de erro por campo (`is-invalid`) e alertas flash de sucesso/erro.
- **Tratamento de Erros Personalizado:** Páginas dedicadas e integradas ao layout para **403 (Acesso Negado)**, **404 (Página Não Encontrada)** e erros inesperados.

---

## 11. Evidências do Funcionamento

Todas as capturas abaixo foram obtidas diretamente da aplicação Spring Boot em execução real e estão organizadas em [`evidencias/`](evidencias/):

| # | Evidência | Arquivo |
| --- | --- | --- |
| 1 | Tela de Login com feedback e credenciais de demonstração | [`evidencias/01-tela-login.png`](evidencias/01-tela-login.png) |
| 2 | Dashboard do Perfil `ADMIN` com métricas completas e menu administrativo | [`evidencias/02-dashboard-admin.png`](evidencias/02-dashboard-admin.png) |
| 3 | Dashboard do Perfil `USER` com funcionalidades autorizadas e cupons ativos | [`evidencias/03-dashboard-user.png`](evidencias/03-dashboard-user.png) |
| 4 | Tentativa de acesso não autorizado (`USER` acessando `/admin/usuarios` -> HTTP 403) | [`evidencias/04-acesso-negado-403.png`](evidencias/04-acesso-negado-403.png) |
| 5 | Funcionalidade Administrativa: Gestão de Usuários e Perfis | [`evidencias/05-funcionalidade-gestao-usuarios.png`](evidencias/05-funcionalidade-gestao-usuarios.png) |
| 6 | Funcionalidade Principal: Gestão de Pedidos Integrada a Cupons | [`evidencias/06-funcionalidade-pedidos.png`](evidencias/06-funcionalidade-pedidos.png) |
| 7 | Layout Responsivo em Viewport Mobile (`390x844`) | [`evidencias/07-layout-responsivo-mobile.png`](evidencias/07-layout-responsivo-mobile.png) |

### Prévia das Evidências

#### 1. Tela de Login
![Tela de Login](evidencias/01-tela-login.png)

#### 2. Dashboard do ADMIN
![Dashboard ADMIN](evidencias/02-dashboard-admin.png)

#### 3. Dashboard do USER
![Dashboard USER](evidencias/03-dashboard-user.png)

#### 4. Acesso Negado (HTTP 403)
![Acesso Negado 403](evidencias/04-acesso-negado-403.png)

#### 5. Gestão de Usuários (ADMIN)
![Gestão de Usuários](evidencias/05-funcionalidade-gestao-usuarios.png)

#### 6. Gestão de Pedidos
![Gestão de Pedidos](evidencias/06-funcionalidade-pedidos.png)

#### 7. Layout Responsivo (Mobile)
![Layout Responsivo Mobile](evidencias/07-layout-responsivo-mobile.png)
