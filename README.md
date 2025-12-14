# Controle de Pedidos

Este projeto é composto por dois serviços Spring Boot (marketplace_api e receiver_api) e um banco de dados PostgreSQL, todos orquestrados via Docker Compose.

## Como subir o projeto

Execute o comando abaixo na raiz do projeto para iniciar todos os containers:

```
docker-compose up -d
```

Ou utilize o script disponível:

```
run-containers.bat
```

Isso irá subir os serviços `postgres`, `marketplace` e `receiver`.

## Como acessar os serviços

Após subir os containers, os serviços estarão disponíveis nos seguintes endereços:

- **marketplace_api**: http://localhost:8081
- **receiver_api**: http://localhost:8082
- **PostgreSQL**: Acessível internamente pelos serviços na porta 5432 (usuário: `postgres`, senha: `postgres`, banco: `controle`).

Você pode acessar os endpoints REST dos serviços utilizando ferramentas como Postman, Insomnia ou `curl`.

## Como desligar os serviços

Para parar e remover todos os containers, execute o comando abaixo na raiz do projeto:

```
docker-compose down
```

Se quiser apenas parar os containers sem removê-los, utilize:

```
docker-compose stop
```

Ou utilize o script disponível:

```
stop-containers.bat
```

## Como cadastrar um webhook

Para cadastrar um webhook, envie uma requisição HTTP para o serviço `marketplace_api` no endpoint `/webhooks`.

Exemplo usando `curl`:

```
curl -X POST http://localhost:8081/webhooks
  -H "Content-Type: application/json"
  -d "{
    \"storeId\": [\"loja1\", \"loja2\"],
    \"event\": [\"ORDER_CREATED\", \"ORDER_PAID\"],
    \"callbackUrl\": \"http://meusistema.com/webhook\"
  }"
```

Exemplo de JSON de entrada:
```json
{
  "storeId": ["loja1", "loja2"],
  "event": ["ORDER_CREATED", "ORDER_PAID"],
  "callbackUrl": "http://meusistema.com/webhook"
}
```

Resposta esperada:
```json
{
  "success": [ /* lista de webhooks cadastrados */ ],
  "failed": [ /* lista de webhooks que falharam */ ]
}
```

> **Obs:** Os valores possíveis para `event` estão definidos no enum `WebhookEventsOptions`.
- `event`: evento do webhook (valores possíveis: ORDER_CREATED, ORDER_PAID, ORDER_PENDING_BILLING, ORDER_BILLED, ORDER_READY, ORDER_SHIPPED)

## Como criar um pedido

Envie uma requisição HTTP para o serviço `marketplace_api` no endpoint `/orders`.

Exemplo usando `curl`:

```
curl -X POST http://localhost:8081/orders
 -H 'Content-Type: application/json' 
 -d "{
        \"storeId\": \"12345\"
     }"
```

Exemplo de JSON de entrada:
```json
{
  "storeId": "12345"
}
```

Resposta esperada:
```json
{
  "id": 1,
  "storeId": "loja1",
  "status": "CREATED",
  "marketplace": "MERCADO_LIVRE"
}
```

> **Obs:** Os valores de `status` e `marketplace` dependem dos enums definidos no projeto.

## Como atualizar a URL de callback de um webhook

Para atualizar a URL de callback de um webhook para um evento específico de uma loja, utilize o endpoint PATCH `/webhooks/{storeId}/{event}`.

Exemplo usando `curl`:

```
curl -X PATCH http://localhost:8081/webhooks/loja1/ORDER_CREATED
  -H "Content-Type: application/json"
  -d "http://novourl.com/webhook"
```

- `storeId`: identificador da loja
- `event`: evento do webhook (valores possíveis: ORDER_CREATED, ORDER_PAID, ORDER_PENDING_BILLING, ORDER_BILLED, ORDER_READY, ORDER_SHIPPED)
- Corpo da requisição: string JSON com a nova URL de callback (exemplo: "http://novourl.com/webhook")

Resposta esperada:
```json
{
  "id": 1,
  "storeId": "loja1",
  "event": "ORDER_CREATED",
  "callbackUrl": "http://novourl.com/webhook"
}
```

## Como consultar um pedido

Para consultar um pedido pelo seu ID, utilize o endpoint GET `/orders/{id}`.

Exemplo usando `curl`:

```
curl http://localhost:8081/orders/1
```

Resposta esperada:
```json
{
  "id": 1,
  "storeId": "loja1",
  "status": "CREATED",
  "marketplace": "MERCADO_LIVRE"
}
```

## Como atualizar o status de um pedido

Para atualizar o status de um pedido, utilize o endpoint PATCH `/orders/{id}/status`.

Exemplo usando `curl`:

```
curl -X PATCH http://localhost:8081/orders/1/status
  -H "Content-Type: application/json"
  -d "\"PAID\""
```

- Corpo da requisição: string JSON com o novo status (exemplo: "READY", "BILLED", "CREATED", "PAID", "PENDING_BILLING", "SHIPPED")
- Os valores possíveis para status estão definidos no enum `OrderStatus`.

Resposta esperada:
```json
{
  "id": 1,
  "storeId": "loja1",
  "status": "PAID",
  "marketplace": "MERCADO_LIVRE"
}
```

## Como validar o resultado

Você pode validar se o Receiver salvou os dados de uma das seguintes formas:

### 1. Verificando os logs do container

Veja os logs do receiver para conferir se o pedido foi processado:

```
docker logs receiver
```

### 2.a Consultando diretamente o banco de dados

Acesse o container do PostgreSQL:

```
docker exec -it controle_postgres psql -U postgres -d controle
```

Depois, execute uma consulta SQL:

```
SELECT * FROM receiver_orders;
```

### 2.b Consultando diretamente o banco de dados para validar se recebeu disparo do evento

Acesse o container do PostgreSQL:

```
docker exec -it controle_postgres psql -U postgres -d controle
```

Depois, execute uma consulta SQL:

```
SELECT * FROM receiver_webhooks;
```

### 2.c Caso não sejá encontrado registros nessas tabelas, pode validar se o marketplace enviou o webhook, consultado as seguintes tabelas:

Acesse o container do PostgreSQL:

```
docker exec -it controle_postgres psql -U postgres -d controle
```

Depois, execute uma consulta SQL:

```
SELECT * FROM webhooks_logs;
```

### 2.c Se mesmo assim não encontrar os registros, verifique se para a ação daquela order tem evento com webhook configurado na seguinte tabela:

Acesse o container do PostgreSQL:

```
docker exec -it controle_postgres psql -U postgres -d controle
```

Depois, execute uma consulta SQL:

```
SELECT * FROM webhooks;
```

## Resumo sobre as tabelas do banco de dados

### Tabela `orders`
- Armazena os pedidos criados no serviço `marketplace_api`.
- Inclui informações como `storeId`, `status` e `marketplace`.
- Útil para gerenciar o ciclo de vida dos pedidos.

### Tabela `webhooks`
- Armazena os webhooks cadastrados, incluindo `storeId`, `event` e `callbackUrl`.
- Elá que é responsável por definir para qual url é disparada no evento para aquela loja/evento.

### Tabela `webhooks_logs`
- Registra os logs de tentativas de envio de webhooks (marketplace), incluindo status e respostas.
- Útil para auditoria e depuração.
- Se não encontrar registros aqui, significa que o marketplace não tentou enviar o webhook.
- Caso ocorra algum erro na hora disparo, irá salvar aqui uma mensagem do inicio do erro encontrado.

### Tabela `receiver_webhooks`
- Armazena os webhooks recebidos pelo serviço `receiver_api`.
- Útil para validar se o receiver recebeu o webhook enviado pelo marketplace.
- Se não encontrar registros aqui, significa que o receiver não recebeu o webhook.

### Tabela `receiver_orders`
- Armazena os pedidos recebidos pelo serviço `receiver_api`.
- Útil para validar se o receiver processou o pedido enviado pelo marketplace.
- Se não encontrar registros aqui, significa que o receiver não processou o pedido.

## Códigos de Erro Customizados (internalCode)

Abaixo estão listados os erros customizados lançados pelo sistema, com seus respectivos códigos internos (`internalCode`) e mensagens amigáveis:

| Nome da Exceção                        | internalCode      | Descrição (friendlyMessage)                                      |
|-----------------------------------------|------------------|------------------------------------------------------------------|
| OrderNotFound (marketplace_api)         | ERR_ORDER_001    | Pedido não encontrado para o id: {id}                            |
| InvalidOrderStatusTransition            | ERR_ORDER_002    | Transição de status inválida de {current} para {next}            |
| WebhookNotFoundByStoreIdAndEvent        | ERR_WEBHOOK_002  | Webhook não encontrado para o storeId: {storeId} e event: {event}|
| WebhookNotFound                        | ERR_WEBHOOK_001  | Webhook não encontrado para o storeId: {id}                      |
| OrderNotFound (receiver_api)            | ERR_ORDER_001    | Pedido não encontrado para o id: {id}                            |
