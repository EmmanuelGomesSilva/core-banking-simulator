# 🏦 Banco API - Spring Boot

API REST de operações bancárias desenvolvida com Spring Boot,
seguindo princípios de arquitetura limpa e domínio rico.

---

## 🚀 Funcionalidades

### 👤 Cliente
- Cadastro de cliente
- Atualização
- Listagem
- Remoção
- Validação de CPF único
- Validação de e-mail único
- Normalização automática de CPF

### 💳 Conta
- Criação de conta vinculada a cliente
- Número sequencial de conta
- Saldo com precisão NUMERIC(19,2)
- Tipo de conta (CORRENTE, POUPANCA)

### 💰 Transações
- Depósito
- Saque
- Transferência entre contas
- Validação de saldo suficiente
- Registro de histórico de transações
- Atomicidade garantida via `@Transactional`

---

## 🧠 Decisões Arquiteturais

### ✔ Modelo Rico de Domínio
A entidade `Conta` protege sua própria integridade:

- Não permite saldo negativo
- Não permite valor inválido
- Centraliza regra de negócio

### ✔ Transações Atômicas
As operações financeiras utilizam `@Transactional`, garantindo:

- Atualização consistente de saldo
- Registro da transação
- Rollback automático em caso de erro

### ✔ Separação de Camadas
- Controller → Entrada e saída HTTP
- Service → Orquestração de regras
- Entity → Regras de domínio
- DTO → Representação externa da API

### ✔ Tratamento Global de Exceções
Uso de `@ControllerAdvice` para:
- Padronização de respostas de erro
- Retorno de status HTTP adequado (400, 404, 409)

---

## 🛠 Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Lombok

---

## 📦 Estrutura do Projeto
- controller
- service
- entity
- repository
- dto
- exception
---

## 🔥 Exemplo de Transação

### POST /transacoes

```json
{
  "tipo": "TRANSFERENCIA",
  "contaOrigemId": "uuid-origem",
  "contaDestinoId": "uuid-destino",
  "valor": 100.00
}
```
Resposta

- 201 Created

- Header: Location: /transacoes/{id}

### Body com TransacaoResponseDTO
```json
{
"id": "uuid-da-transacao",
"tipo": "TRANSFERENCIA",
"valor": 100.00,
"dataHora": "2026-02-22T14:30:00",
"contaOrigemId": "uuid-origem",
"contaDestinoId": "uuid-destino"
}
```
---

## 🧪 Regras Implementadas

- Valor da transação deve ser maior que zero

- Saldo nunca pode ficar negativo

- Conta origem e destino não podem ser iguais

- Conta destino é obrigatória em transferência

- CPF e email são únicos

- Rollback automático em falha
---

## 📈 Próximas Melhorias

- Implementar controle de concorrência com @Version

- Paginação nas listagens

- Testes automatizados (JUnit / MockMvc)

- Limite de crédito

- Documentação com Swagger
---

## 🎯 Objetivo do Projeto

Demonstrar:

- Conhecimento em arquitetura backend

- Modelagem de domínio rica

- Controle transacional

- Boas práticas REST

- Tratamento adequado de exceções

- Evolução incremental de software

---

## 📌 Versões

- v1.0 - CRUD completo com controle transacional
- v1.1 - Paginação
- v1.2 - Controle de concorrência
- v1.3 - Swagger
---