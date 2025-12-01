# API Autobots — Atividade 4

## Tecnologias Utilizadas

- Java 17

- Spring Boot

- Spring Web

- Spring Data JPA

- Spring Security

- JWT (Json Web Token)

- Spring HATEOAS

- MySQL

- Lombok

- Maven

---

## Como Executar o Projeto

### Pré-requisitos

- JDK 17 instalado

- Maven instalado

- MySQL instalado e rodando

## Configuração do Banco de Dados (MySQL)

Criar o banco manualmente:

```SQL
CREATE DATABASE autobots;
```


## Configurar as credenciais no arquivo
src/main/resources/application.properties:

```
spring.datasource.url=jdbc:mysql://localhost:3306/autobots?useSSL=false&serverTimezone=UTC
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# JWT
autobots.jwt.assinatura=MINHA_CHAVE_SECRETA
```
Caso esteja usando outro nome de banco, usuário ou senha, ajuste na URL.


### Rodando o projeto
```bash
mvn spring-boot:run
```

### A API ficará disponível em:

http://localhost:8080

## Autenticação (Login + JWT)
### POST /login

Envia as credenciais e recebe um token JWT.

Request Body:
```json
{
  "login": "admin",
  "senha": "123456"
}
```

Response:
```json
{
  "token": "jwt-aqui"
}
```

Para acessar endpoints protegidos, envie o token:

Authorization: Bearer <seu-token>

## Papéis (Roles)

A API utiliza controle de acesso baseado em função.

Role	Permissões

- ADMIN	Acesso total

- GERENTE	Acesso total a empresas / serviços / mercadorias / veículos / usuários

- VENDEDOR	Pode visualizar usuários (cliente), veículos, serviços e mercadorias

- CLIENTE	Pode visualizar mercadorias e serviços

As permissões são controladas via @PreAuthorize.

---

# Endpoints da API

## A API contém seis módulos principais:

/empresas

/usuarios

/veiculos

/mercadorias

/servicos

/vendas

## Cada seção abaixo contém endpoints e JSONs de exemplo.

### 1. EMPRESA
GET /empresas

Retorna todas as empresas.

GET /empresas/{id}

Retorna uma empresa pelo ID.

POST /empresas

Cadastro de empresa.
```json
{
  "nomeFantasia": "Auto Peças Brasil",
  "razaoSocial": "Auto Peças Brasil LTDA",
  "cnpj": "12.345.678/0001-99"
}
```
PUT /empresas/{id}

Atualização de empresa.
```json
{
  "nomeFantasia": "Auto Peças Atualizada",
  "razaoSocial": "Auto Peças Atualizada LTDA",
  "cnpj": "12.345.678/0001-99"
}
```
DELETE /empresas/{id}

Remove a empresa informada.

Associação de Usuário a Empresa

POST /empresas/{idEmpresa}/usuarios/{idUsuario}

Remover associação

DELETE /empresas/{idEmpresa}/usuarios/{idUsuario}

### 2. USUÁRIO
GET /usuarios

Retorna todos os usuários.

GET /usuarios/{id}

Retorna um usuário pelo ID.

POST /usuarios

Cadastro de usuário.
```json
{
  "nome": "João da Silva",
  "email": "joao@email.com",
  "telefones": [
    { "ddd": "12", "numero": "999999999" }
  ]
}
```

PUT /usuarios/{id}
```json
{
  "nome": "João Atualizado",
  "email": "joao.novo@email.com"
}
```

DELETE /usuarios/{id}

Criar Credencial para Usuário

POST /usuarios/{id}/credenciais
```json
{
  "nomeUsuario": "joaosilva",
  "senha": "123456"
}
```
### 3. VEÍCULO

GET /veiculos

GET /veiculos/{id}

POST /veiculos
```json
{
  "modelo": "Fiat Uno",
  "marca": "Fiat",
  "ano": 2012,
  "placa": "ABC-1234"
}
```

PUT /veiculos/{id}
```json
{
  "modelo": "Fiat Argo",
  "marca": "Fiat",
  "ano": 2020,
  "placa": "XYZ-9876"
}
```

DELETE /veiculos/{id}

### 4. MERCADORIA

GET /mercadorias

GET /mercadorias/{id}

POST /mercadorias
```json
{
  "nome": "Pneu Aro 15",
  "descricao": "Pneu Continental 195/65",
  "preco": 350.90
}
```

PUT /mercadorias/{id}
```json
{
  "nome": "Pneu Aro 16",
  "preco": 399.90
}
```

DELETE /mercadorias/{id}

### 5. SERVIÇO

GET /servicos

GET /servicos/{id}

POST /servicos
```json
{
  "descricao": "Troca de óleo",
  "preco": 120.00
}
```

PUT /servicos/{id}
```json
{
  "descricao": "Troca de óleo sintético",
  "preco": 180.00
}
```

DELETE /servicos/{id}

### 6. VENDA

GET /vendas

GET /vendas/{id}

POST /vendas
```json
{
  "clienteId": 1,
  "funcionarioId": 2,
  "veiculoId": 3,
  "valor": 599.90,
  "data": "2025-01-10"
}
```
PUT /vendas/{id}
```json
{
  "valor": 699.90
}
```
DELETE /vendas/{id}
