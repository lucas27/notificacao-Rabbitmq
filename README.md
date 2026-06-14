# 🔗 NotificaçãoBOT
Projeto desenvolvido com o objetivo de consolidar o aprendizado em arquiteturas orientadas a eventos utilizando Message Brokers (RabbitMQ), além do aprofundamento em APIs REST robustas, tratamento de concorrência e testes.

## 🛠️ Tecnologias Utilizadas
- **Java 17** 
- **Spring Boot 4**
- **Spring Web** (MVC)
- **Spring Data JPA**
- **PostgreSQL**
- **Github action(CI/CD)**
- **Docker**
- **JUnit 5 & Mockito (Testes Unitários)**
- **Swagger**
- **Spring AMQP (RabbitMQ)**

## ⚙️ Como Funciona a API
### 1. Criar uma mensagem para producer:
`POST /producer`
- **body(JSON):** `{"destino": "string", "mensagem": "string", "tipo": "EMAIL"}`
- **Retorno:** `código 202, mensagem PENDENTE`

### 2. Pegar todos os registros do BD:
`GET /registros`
- **retorno:** `[ {"id": UUID, "destino": "string", "tipo": "EMAIL" or "SMS", "mensagem": "string", "status": "PENDENTE", "dataTentativa": LocalDateTime} ]`

### 3. Pegar o último registro:
`GET /ultimo`
- **retorno unico:** `{"id": UUID, "destino": "string", "tipo": "EMAIL" or "SMS", "mensagem": "string", "status": "PENDENTE", "dataTentativa": LocalDateTime}`

### 4. Remover um registro:
`DELETE /{id}`
- **retorno:** `código 200, dados deletados com sucesso`

### 5. Para acessar o swagger:
`localhost:8080/swagger-ui.html`

## 💻 Como Rodar o Projeto
1. Clone o repositório:
```bash
git clone https://github.com/lucas27/notificacao-Rabbitmq.git
```
2. Modifique o application.yaml:
```
rabbitmq:
    username: ${RABBITMQ_USERNAME}
    password: ${RABBITMQ_PASSWORD}
datasource:
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
```