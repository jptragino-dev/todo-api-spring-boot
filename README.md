# Todo API — Spring Boot

[![CI](https://github.com/jptragino-dev/todo-api-spring-boot/actions/workflows/ci.yml/badge.svg)](https://github.com/jptragino-dev/todo-api-spring-boot/actions/workflows/ci.yml)

API REST para gerenciamento de tarefas, feita com Java e Spring Boot.

## Tecnologias

- Java 17
- Spring Boot 4 (Web MVC, Data JPA, Validation)
- Banco H2 em memória
- Swagger / OpenAPI (springdoc)
- JUnit 5 + MockMvc
- GitHub Actions (CI)

## Funcionalidades

- CRUD completo de tarefas
- Validação dos dados de entrada (título obrigatório, limite de tamanho)
- Respostas HTTP corretas: `201` ao criar, `204` ao deletar, `400` para dados inválidos e `404` para tarefa inexistente
- Tratamento de erros centralizado, com mensagens em JSON
- Documentação interativa com Swagger UI
- Testes de integração cobrindo todos os endpoints

## Endpoints

| Método | Rota | Descrição | Sucesso |
|--------|------|-----------|---------|
| POST | `/tasks` | Criar tarefa | 201 |
| GET | `/tasks` | Listar todas | 200 |
| GET | `/tasks/{id}` | Buscar por ID | 200 |
| PUT | `/tasks/{id}` | Atualizar tarefa | 200 |
| PATCH | `/tasks/{id}/concluir` | Marcar como concluída | 200 |
| DELETE | `/tasks/{id}` | Deletar tarefa | 204 |

## Como rodar

```bash
git clone https://github.com/jptragino-dev/todo-api-spring-boot.git
cd todo-api-spring-boot/todo-api
./mvnw spring-boot:run
```

- API: http://localhost:8080/tasks
- Swagger UI: http://localhost:8080/swagger-ui.html
- Console do H2: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:tododb`, usuário `sa`, sem senha)

## Testes

```bash
cd todo-api
./mvnw test
```

## Exemplos

Criar tarefa:

```http
POST /tasks
Content-Type: application/json

{
  "titulo": "Estudar Java",
  "descricao": "Terminar curso da FIAP"
}
```

Erro de validação (`400`):

```json
{
  "timestamp": "2026-12-10T16:30:00",
  "status": 400,
  "erro": "O título da tarefa não pode ser vazio"
}
```
