# Flip Backend

Backend da aplicação Flip, construído com **Java 25**, **Spring Boot 4.1.2**, **Maven** e **PostgreSQL**.

O projeto usa os starters `spring-boot-starter-web` (API REST), `spring-boot-starter-data-jpa` (JPA/Hibernate), `spring-boot-starter-validation` e o driver JDBC do PostgreSQL.

## Pré-requisitos

- **JDK 25** (o `java.version` do projeto é `25`).
- **Podman** com `podman-compose` **ou** **Docker** com Docker Compose.
- O repositório inclui o Maven Wrapper (`./mvnw`), portanto não é necessário instalar o Maven separadamente.

## Subindo o banco de dados local

O `compose.yaml` define um serviço `postgres` com a imagem `postgres:17-alpine`, container `flip-postgres-dev`, exposto na porta `5432` e com os seguintes dados:

- Banco: `flip_db`
- Usuário: `flip_user`
- Senha: `flip_password`

Suba o container em segundo plano:

```bash
podman compose up -d
```

Alternativa equivalente com Docker:

```bash
docker compose up -d
```

### Comandos úteis do dia a dia

Verificar se o container está rodando:

```bash
podman ps
# ou
docker ps
```

Validar a saúde do banco (comando `pg_isready` dentro do container):

```bash
podman exec flip-postgres-dev pg_isready -U flip_user -d flip_db
# ou
docker exec flip-postgres-dev pg_isready -U flip_user -d flip_db
```

Parar o container:

```bash
podman stop flip-postgres-dev
# ou
docker stop flip-postgres-dev
```

Os dados do PostgreSQL são mantidos no volume persistente nomeado `flip_pgdata`, montado em `/var/lib/postgresql/data`. Assim, as informações não são perdidas ao parar ou recriar o container.

## Configuração de Profiles (Spring Boot)

- **`application.yml`**: define o nome da aplicação como `flip-backend` e ativa o profile `dev` por padrão por meio de `spring.profiles.active: ${SPRING_PROFILES_ACTIVE:dev}`. A variável de ambiente `SPRING_PROFILES_ACTIVE` pode ser usada para sobrescrever o profile ativo.
- **`application-dev.yml`**: traz a configuração local, conectando a aplicação ao PostgreSQL do container em `jdbc:postgresql://localhost:5432/flip_db`, com usuário `flip_user` e senha `flip_password`. O JPA usa `ddl-auto: update`, `show-sql: true` e `format_sql: true`.

> Antes de executar a aplicação, suba o banco conforme a seção anterior, pois o profile `dev` espera o PostgreSQL disponível em `localhost:5432`.

## Executando a aplicação

### Via terminal

Com o banco já em execução:

```bash
./mvnw spring-boot:run
```

O profile `dev` será ativado automaticamente, pois é o valor padrão em `application.yml`.

### Via IDE

- **VS Code**: instale as extensões *Extension Pack for Java* e *Spring Boot Tools* e execute a classe principal da aplicação (`@SpringBootApplication`) pela opção **Run**, ou execute o goal Maven `spring-boot:run` no painel **Maven**.
- **IntelliJ IDEA**: crie uma configuração do tipo **Spring Boot** apontando para a classe principal e clique em **Run**, ou execute o goal `spring-boot:run` pelo painel **Maven** (o plugin `spring-boot-maven-plugin` está configurado no `pom.xml`).
