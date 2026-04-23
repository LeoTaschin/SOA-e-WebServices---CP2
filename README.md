# Checkpoint 2 — API REST com Spring Boot

**Disciplina:** Arquitetura SOA e Web Services  
**Professor:** Carlos Eduardo Machado de Oliveira  

## Integrantes do Grupo

- (adicione os nomes dos integrantes aqui)

---

## Sobre o Projeto

API REST para gerenciamento de **Pedidos**, desenvolvida com Spring Boot 3 e banco de dados H2 em memória.

## Tecnologias

- Java 17
- Spring Boot 3.2.5
- Spring Web / Spring Data JPA
- H2 Database (banco em memória)
- Lombok
- Jakarta Validation

## Como Executar

```bash
# Clonar o repositório
git clone <url-do-repo>
cd checkpoint2

# Executar com Maven
./mvnw spring-boot:run
```

A aplicação sobe na porta **8085**.  
Console do H2: [http://localhost:8085/h2-console](http://localhost:8085/h2-console)  
- JDBC URL: `jdbc:h2:file:~/testdb`
- Username: `sa`
- Password: `password`

---

## Estrutura do Projeto

```
src/main/java/br/com/fiap/checkpoint2/
├── Checkpoint2Application.java
├── controller/
│   └── PedidoController.java
├── model/
│   └── Pedido.java
├── repository/
│   └── PedidoRepository.java
└── service/
    └── PedidoService.java
```

---

## Endpoints da API

| Método | URL              | Descrição                        |
|--------|------------------|----------------------------------|
| POST   | /pedidos         | Cria um novo pedido              |
| GET    | /pedidos         | Lista todos os pedidos           |
| GET    | /pedidos/{id}    | Busca pedido pelo ID             |
| PUT    | /pedidos/{id}    | Atualiza um pedido existente     |
| DELETE | /pedidos/{id}    | Remove um pedido pelo ID         |

---

## Exemplos de Requisições (Postman)

### Criar Pedido — POST /pedidos

```json
{
  "clienteNome": "João Silva",
  "valorTotal": 150.00
}
```

### Atualizar Pedido — PUT /pedidos/1

```json
{
  "clienteNome": "João Silva Atualizado",
  "valorTotal": 200.00
}
```

### Respostas de Erro

- `400 Bad Request` — validação falhou (ex: nome vazio ou valor negativo)
- `404 Not Found` — pedido não encontrado para o ID informado
- `204 No Content` — pedido removido com sucesso
