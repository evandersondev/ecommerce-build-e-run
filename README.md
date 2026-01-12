<h1 align="center">
  E-commerce
</h1>

<p align="center">
 <img src="https://img.shields.io/static/v1?label=Social&message=@evandersondev&color=EA2027&labelColor=000000" alt="@evandersondev" />
 <img src="https://img.shields.io/static/v1?label=Tipo&message=Curso&color=EA2027&labelColor=000000" alt="Curso" />
</p>

API de e-commerce utilizando Spring Boot e Spring Data JPA, nesse projeto implementei funcionalidades como cadastro de pedidos, listagem com paginação, detalhamento completo dos pedidos e aprendi a utilizar as annotations, desenvolvido no curso Formação Spring Boot da Build & Run..

## Tecnologias

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [PostgreSQL](https://www.postgresql.org/)
- [Docker](https://www.docker.com/)

## Práticas adotadas

- API REST
- Consultas com Spring Data JPA
- Injeção de Dependências
- Docker
- Dto
- Mappers
- Carregamento de dados

## Como Executar

- Clonar repositório git
- Construir o projeto:

```
$ ./mvnw clean package
```

- Executar a aplicação:

```
$ java -jar target/ecommerce-1.0.0.jar
```

A API poderá ser acessada em [localhost:8080](http://localhost:8080).

## API Endpoints

- Criar Usuário

```http
POST http://localhost:8080/users
Content-Type: application/json

{
    "fullName": "John Doe",
    "address": "123 Main St",
    "number": "555-1234",
    "complement": "Apt 101"
}
```

<br>

- Buscar usuário por ID

```http
GET http://localhost:8080/users/{userId}
```

<br>

- Deletar usuário por ID

```http
DELETE http://localhost:8080/users/{userId}
```

- Criar Pedido

```http
POST http://localhost:8080/orders
Content-Type: application/json

{
    "userId": "a8e1ac08-2967-47e7-9cc5-ea15f8887180",
    "items": [
        {
            "productId": 1,
            "quantity": 2
        },
        {
            "productId": 2,
            "quantity": 1
        }
    ]
}
```

- Listar pedidos
  > Paramentros: [int page, int pageSize]

```http
GET http://localhost:8080/orders
```

<br>

- Buscar pedido por ID

```http
GET http://localhost:8080/orders/{orderId}
```
