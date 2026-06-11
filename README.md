# Blockchain DUAT Platform

Backend Spring Boot para gestão de processos DUAT com autenticação JWT, auditoria relacional, rastreabilidade em
blockchain local, gestão documental, pesquisa avançada e exportação de relatórios.

## Requisitos

- Java 21
- Maven 3.9+
- PostgreSQL 15+
- Docker 24+ (opcional, recomendado para a equipa de frontend)

## Configuração rápida

A aplicação usa o perfil `dev` por omissão.

Variáveis principais:

- `DUAT_DB_USERNAME`
- `DUAT_DB_PASSWORD`
- `DUAT_DB_JDBC_URL`
- `JWT_ACCESS_SECRET`
- `JWT_REFRESH_SECRET`
- `APP_STORAGE_BASE_PATH`
- `APP_BOOTSTRAP_SUPER_ADMIN_USERNAME`
- `APP_BOOTSTRAP_SUPER_ADMIN_PASSWORD`
- `APP_BOOTSTRAP_SUPER_ADMIN_EMAIL`
- `APP_BOOTSTRAP_SUPER_ADMIN_FULL_NAME`

## Executar

```bash
mvn spring-boot:run
```

## Executar com Docker

Para subir o backend e o PostgreSQL juntos:

```bash
docker compose up --build
```

Serviços disponíveis:

- API backend: `http://localhost:8095`
- Swagger UI: `http://localhost:8095/swagger-ui.html`
- OpenAPI: `http://localhost:8095/api-docs`
- PostgreSQL: `localhost:5432`

Credenciais padrão no `docker-compose.yml`:

- Base de dados: `postgres` / `postgres`
- Base de dados PostgreSQL: `blockchain_duat_platform`
- Super admin inicial: `superadmin`
- Password do super admin: `ChangeMe123!`

Para parar os serviços:

```bash
docker compose down
```

Para remover também os volumes persistentes:

```bash
docker compose down -v
```

## Testar

```bash
mvn test
```

## Endpoints principais

- `POST /api/auth/register`
- `POST /api/auth/users`
- `POST /api/auth/login`
- `POST /api/auth/refresh`
- `GET /api/public/duats`
- `POST /api/duats`
- `PUT /api/duats/{id}`
- `POST /api/duats/{id}/analysis`
- `POST /api/duats/{id}/approve`
- `POST /api/duats/{id}/reject`
- `POST /api/duats/{id}/correction`
- `POST /api/duats/{id}/finalize`
- `POST /api/duats/{id}/documents`
- `GET /api/documents/{id}/download`
- `GET /api/reports/duats`

## Segurança

- Pesquisa pública disponível em `GET /api/public/duats`
- Registo público limitado a `TECNICO`
- Criação de `SUPERVISOR` e `SUPER_ADMIN` reservada a `SUPER_ADMIN`
- `SUPER_ADMIN` é inicializado automaticamente quando não existir nenhum utilizador com essa função

## Documentação API

- `GET /api-docs`
- `GET /swagger-ui.html`

## Ficheiros Docker

- `Dockerfile`: build multi-stage da aplicação Spring Boot
- `docker-compose.yml`: sobe backend + PostgreSQL com volumes persistentes
- `.dockerignore`: reduz o contexto de build do Docker

