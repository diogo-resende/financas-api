# Finanças API

API REST para controle de finanças pessoais desenvolvida com Java, Spring Boot e PostgreSQL.

## Tecnologias

- Java 21
- Spring Boot 4.0.5
- Spring Security + JWT
- PostgreSQL
- Flyway
- Swagger / SpringDoc

## Como rodar

### Pré-requisitos
- Java 21
- PostgreSQL

### Configuração

1. Crie o banco de dados:
```sql
CREATE DATABASE financas_db;
```

2. Configure as credenciais em `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    username: seu_usuario
    password: sua_senha
```

3. Rode o projeto:
```bash
./mvnw spring:boot run
```

4. Acesse a documentação:
http://localhost:8080/swagger-ui/index.html


## Endpoints

### Auth
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | /auth/register | Cadastro de usuário |
| POST | /auth/login | Login, retorna JWT |

### Categorias
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | /categories | Lista categorias |
| POST | /categories | Cria categoria |
| PUT | /categories/{id} | Atualiza categoria |
| DELETE | /categories/{id} | Remove categoria |

### Transações
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | /transactions | Lista transações |
| GET | /transactions/{id} | Detalhe da transação |
| POST | /transactions | Cria transação |
| PUT | /transactions/{id} | Atualiza transação |
| DELETE | /transactions/{id} | Remove transação |

### Relatórios
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | /reports/monthly?year=&month= | Resumo mensal |