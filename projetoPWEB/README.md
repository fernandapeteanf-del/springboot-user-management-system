# Projeto Web Development (PWEB) – Foodtech Full Stack com Spring Boot

Aplicação Web Full Stack completa desenvolvida com **Java**, **Spring Boot 3**, **Spring Data JPA**, **Hibernate**, **Thymeleaf**, **HTML5**, **CSS3 personalizado** e **Bootstrap 5**, a partir da análise da modelagem UML do Astah (`foodtech-completo.asta`) e das classes legadas.

---

## 1. Diagnóstico da Estrutura Atual e Análise do Astah

### Estrutura Original Encontrada:
1. **`astah/foodtech-completo.asta`**: Modelo UML contendo 17 classes com associações, multiplicidades, notas explicativas e metadados referenciando a planilha analítica `05_foodtechs.xlsx`.
2. **`Java class/`**: Classes Java geradas pelo exportador do Astah.

### Inconsistências Identificadas na Geração do Astah:
- **Classes Placeholder de Tipos Primitivos/Utilitários**: O Astah gerou arquivos como `BigDecimal.java`, `LocalDate.java`, `LocalDateTime.java`, `String.java` e `YearMonth.java` na raiz do diretório por ausência de especificação de pacotes padrão da JDK (`java.math`, `java.time`, `java.lang`).
- **Atributos como Vetores (`[]`)**: Atributos como `String[] cidade`, `String[] estado`, `LocalDateTime[] dataPrevisao`, `int[] notaNps`, `BigDecimal[] tempoPrevistoMin` foram gerados como arrays porque no diagrama Astah a multiplicidade foi modelada como opcional (`0..1`) ou indefinida. Na aplicação Spring Boot/JPA foram normalizados para atributos escalares anuláveis (`String`, `LocalDateTime`, `Integer`, `BigDecimal`).
- **Ausência de Anotações de Persistência**: As classes geradas pelo Astah continham apenas declarações simples de atributos sem `@Entity`, `@Id`, `@GeneratedValue`, `@Column` ou anotações relacionais.
- **Ausência de Mapeamento de Relacionamentos**: O Astah não gerou os atributos das associações navegáveis (chaves estrangeiras e coleções inversas). Foram implementadas todas as anotações `@ManyToOne`, `@OneToMany`, `@OneToOne`, `@JoinColumn`, configurando os lados proprietários e inversos (`mappedBy`) para evitar recursões infinitas e garantir integridade referencial.
- **Ausência de Pacotes e Encapsulamento**: Os arquivos originais não tinham declaração de `package`, construtores, getters e setters.

---

## 2. Entidade Periférica Implementada: `CupomDesconto`

- **Domínio**: Em plataformas de Foodtech (delivery e marketplace gastronômico), cupons de desconto são essenciais para aquisição e fidelização de clientes.
- **Relacionamentos**:
  - Pertence a uma **`Foodtech`** (`@ManyToOne` com `CupomDesconto`, `@OneToMany` em `Foodtech`).
  - Vincula-se aos **`Pedidos`** (`@ManyToOne` em `Pedido`, `@OneToMany` em `CupomDesconto`), atendendo diretamente ao atributo legado `Pedido.desconto` e à regra de integridade:
    $$\text{total} = \sum (\text{itens.subTotal}) + \text{taxaEntrega} - \text{desconto}$$
- **Atributos**:
  - `id` (Long, PK)
  - `codigo` (String, único, ex: "PRIMEIRACOMPRA", "FOOD10")
  - `descricao` (String)
  - `percentualDesconto` (BigDecimal)
  - `valorMinimoPedido` (BigDecimal)
  - `dataValidade` (LocalDate)
  - `ativo` (Boolean)
- **Integração**: Implementado em todas as camadas (Entidade, Repositório, Serviço, Controller com CRUD completo e templates Thymeleaf).

---

## 3. Arquitetura em Camadas do Projeto

```
projetoPWEB/
├── pom.xml                                    # Dependências Spring Boot, JPA, Thymeleaf, H2
├── mvnw / mvnw.cmd / .mvn/                    # Maven Wrapper para execução imediata
└── src/
    └── main/
        ├── java/com/foodtech/pweb/
        │   ├── ProjetoPwebApplication.java    # Classe principal de inicialização
        │   ├── config/
        │   │   └── DataLoader.java            # Carga inicial com dados realistas do ecossistema
        │   ├── entity/                        # 18 Entidades de Domínio com JPA/Hibernate
        │   │   ├── Foodtech.java
        │   │   ├── Empresa.java
        │   │   ├── Cliente.java
        │   │   ├── Produto.java
        │   │   ├── Pedido.java
        │   │   ├── ItemPedido.java
        │   │   ├── HistoricoStatusPedido.java
        │   │   ├── Pagamento.java
        │   │   ├── Reembolso.java
        │   │   ├── Entrega.java
        │   │   ├── Estoque.java
        │   │   ├── Atendimento.java
        │   │   ├── Avaliacao.java
        │   │   ├── PlanoAssinatura.java
        │   │   ├── Assinatura.java
        │   │   ├── OperacaoLogistica.java
        │   │   ├── FinanceiroMensal.java
        │   │   └── CupomDesconto.java          # Entidade Periférica
        │   ├── repository/                    # 18 Interfaces Spring Data JPA
        │   ├── service/                       # 18 Classes de Serviço com Regras de Negócio
        │   └── controller/                    # 18 Controllers REST/Web + HomeController
        └── resources/
            ├── application.properties         # Configuração Spring Boot, DataSource, JPA e H2
            ├── META-INF/
            │   └── persistence.xml            # Configuração formal da unidade de persistência (JPA)
            ├── static/
            │   ├── css/custom.css             # Paleta Color Hunt e estilizações personalizadas
            │   └── js/main.js                 # Confirmações e interatividade frontend
            └── templates/                     # Páginas Thymeleaf com Bootstrap 5
                ├── layout/base.html           # Layout padrão, navbar, breadcrumbs e alertas
                ├── index.html                 # Dashboard interativo com estatísticas e métricas
                └── [18 pastas de CRUDs]/      # lista.html, form.html e detalhes.html
```

---

## 4. Identidade Visual e Front-end

- **Paleta de Cores (Color Hunt)**:
  - **Navy Slate (`#0f172a`, `#1e293b`)**: Cabeçalho, navbar e rodapé institucional.
  - **Flame Coral / Warm Orange (`#ea580c`)**: Cor de destaque, botões primários e identidade Foodtech.
  - **Sky Blue (`#0284c7`)**: Ações secundárias e badges informativos.
  - **Emerald Green (`#059669`)**: Indicadores de sucesso, valores monetários e cupons.
  - **Clean Slate Background (`#f8fafc`)**: Fundo leve com contraste visual ergonômico.
  - **Superfícies (`#ffffff`)**: Cards elevados com sombras suaves (`box-shadow`).
- **Bootstrap 5**:
  - Componentes responsivos: Navbar colapsável com dropdowns categorizados, stat cards com ícones vetoriais, formulários com validação visual, tabelas zebradas com hover e botões com modais de confirmação.

---

## 5. Como Executar a Aplicação

### Pré-requisitos:
- **Java JDK 17 ou superior** instalado.

### Executando pelo Terminal:
1. Abra o terminal na pasta `projetoPWEB`:
   ```bash
   cd projetoPWEB
   ```
2. Execute com o Maven Wrapper:
   - **No Windows (PowerShell / CMD)**:
     ```cmd
     .\mvnw spring-boot:run
     ```
   - **No Linux / macOS**:
     ```bash
     ./mvnw spring-boot:run
     ```
   *(Ou utilize `mvn spring-boot:run` se tiver o Maven configurado no seu PATH).*

3. Acesse a aplicação no navegador:
   - **Aplicação Principal**: [http://localhost:8080](http://localhost:8080)
   - **H2 Database Console**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
     - JDBC URL: `jdbc:h2:mem:foodtechdb`
     - Usuário: `sa`
     - Senha: *(em branco)*
