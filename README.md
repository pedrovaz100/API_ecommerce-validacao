# E-commerce Validação API

Projeto completo em **Java + Spring Boot** usando:

- **Lombok**
- **Spring Data JPA**
- **H2 Database**
- **Bean Validation**

Ele foi montado com base no seu projeto de exemplo, mas deixado mais completo, organizado e pronto para entrega/estudo.

## O que o projeto tem

- CRUD de usuários
- validação com `@Valid`
- validações prontas: `@NotBlank`, `@Email`, `@Size`, `@Min`, `@Max`, `@NotNull`
- validação customizada de maioridade com `@Adult`
- validação customizada por perfil com `@UserRoleValidation`
- tratamento global de erros
- banco H2 configurado
- resposta separada em DTO para não devolver senha

## Perfis de usuário

- `CLIENT`
- `SUPPLIER`

## Regras aplicadas

- nome obrigatório
- email obrigatório e válido
- senha com no mínimo 8 caracteres
- maior de idade
- rating entre 1 e 5
- cliente precisa de CPF
- fornecedor precisa de CNPJ
- email, CPF e CNPJ não podem repetir

## Como rodar

```bash
mvn spring-boot:run
```

A API sobe em:

```bash
http://localhost:8080
```

## H2 Console

```bash
http://localhost:8080/h2-console
```

Use:

```bash
JDBC URL: jdbc:h2:mem:ecommerce
User Name: sa
Password:
```

## Endpoints

### Listar usuários

```http
GET /users
```

### Buscar por id

```http
GET /users/{id}
```

### Criar usuário

```http
POST /users
Content-Type: application/json
```

Exemplo CLIENT:

```json
{
  "name": "Bruce Wayne",
  "cpf": "52998224725",
  "email": "bruce@wayne.com",
  "password": "Batman@123",
  "birthDate": "1990-02-19",
  "rating": 5,
  "role": "CLIENT"
}
```

Exemplo SUPPLIER:

```json
{
  "name": "Wayne Suppliers",
  "cnpj": "27865757000102",
  "email": "fornecedor@wayne.com",
  "password": "Fornecedor@123",
  "birthDate": "1988-08-10",
  "rating": 4,
  "role": "SUPPLIER"
}
```

### Atualizar usuário

```http
PUT /users/{id}
```

### Deletar usuário

```http
DELETE /users/{id}
```

## Estrutura

```bash
src/main/java/com/fiap/ecommerce
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
├── service
└── validation
```
