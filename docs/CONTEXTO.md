# Contexto Atual — Flip Backend

## Decisões Arquiteturais

### Stack e Infraestrutura

- **Stack:** Java 25, Spring Boot 4.1.2, Maven, Spring Web, Spring Data JPA/Hibernate, Bean Validation e PostgreSQL 17.
- **Banco local:** PostgreSQL via `podman compose up -d` (ou `docker compose up -d`).
- **Migrations:** **Flyway** desde a v0.1 (`src/main/resources/db/migration/V1__...sql`), com Hibernate configurado para `ddl-auto: validate`.
- **Documentação da API:** Swagger / OpenAPI (`springdoc-openapi`).
- **Tratamento de erros:** Centralizado via `@RestControllerAdvice` retornando `ProblemDetail` (RFC 7807).
- **Testes:** JUnit + Mockito para regras de negócio e testes de integração ao longo da evolução.

### Convenções de Código e Estrutura

- **Organização de pacotes (por camada técnica):** `controller`, `service`, `repository`, `entity`, `dto`, `exception`, `config`.
- **Sem Lombok e sem MapStruct:** mapeamento manual entre entidades e DTOs para clareza e aprendizado.
- **DTOs:** utilizar Java `record`.
- **Tipos base:**
  - IDs das entidades: `UUID` (`java.util.UUID` / tipo `UUID` nativo no PostgreSQL).
  - Valores monetários: `BigDecimal` (`NUMERIC(19, 2)`), sempre positivos (`> 0`).
  - Datas com hora: `OffsetDateTime` no Java + `TIMESTAMPTZ` no PostgreSQL.
  - Enums: persistidos como string (`@Enumerated(EnumType.STRING)`).

### Regras de Domínio (v0.1 vs Evolução)

- **Usuários e Autenticação:** tabela `usuario` já contém `email` (único), `senha_hash` e `criado_em`, mas a **v0.1** opera com usuário padrão (seed em `dev`, sem login). Spring Security + JWT entram na **v0.2**.
- **Contas (`ContaTipo`):** `CONTA_CORRENTE`, `DINHEIRO_FISICO`, `CARTAO_CREDITO`. Na v0.1 o cartão funciona como conta simples; fatura detalhada, fechamento e parcelamento ficam para **v0.2/v0.3**.
- **Transações (`TransacaoTipo` e `TransacaoStatus`):**
  - Tipos: `RECEITA`, `DESPESA`, `TRANSFERENCIA_ENTRADA`, `TRANSFERENCIA_SAIDA`.
  - Status: `EFETIVADA`, `PENDENTE`, `PLANEJADA`.
  - **Transferências:** modelo de **dupla perna** (2 registros em `transacao` — uma `TRANSFERENCIA_SAIDA` na origem e uma `TRANSFERENCIA_ENTRADA` no destino — ligados pelo mesmo `transferencia_id` UUID, gerenciados juntos em `@Transactional`).
  - **Cálculo de saldo:** dinâmico (`saldo_inicial` + soma de `RECEITA`/`TRANSFERENCIA_ENTRADA` − soma de `DESPESA`/`TRANSFERENCIA_SAIDA`), considerando **apenas** transações com status `EFETIVADA`.
- **Tags:** pertencem ao usuário (`id_usuario NOT NULL`), com conjunto de tags padrão copiado na criação do usuário para que ele possa editar ou excluir livremente. Relacionamento N:N com `transacao` via `transacao_tag`.
- **Recorrência (`PadraoRecorrencia`):** adiada para depois que a base CRUD (Contas, Tags e Transações) estiver consolidada.

### Padrão de Issues (GitHub)

- Prefixo no título (`[Feat]`, `[Fix]`, `[Chore]`) e labels combinando tipo (`feat`, `fix`, `chore`) + contexto (`backend`, `database`, `infra`, `docs`).

## Estado Atual

- [x] Issue #1: Configurar ambiente local com Docker/Podman Compose, Spring Profiles (`dev`) e dependências base no `pom.xml`.
- [x] Issue #3: Configurar Flyway e modelar entidades JPA, Enums e repositórios base.
- [x] Issue #9: Configurar tratamento global de erros (`ProblemDetail`), Swagger/OpenAPI e CORS.
- [ ] Issue #5: Implementar CRUD de Contas (Carteiras).
- [ ] Issue #6: Implementar CRUD de Tags e Transações com filtro por período.
