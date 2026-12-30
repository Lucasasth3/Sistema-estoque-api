# Sistema de Estoque

API de gestão de estoque que estou construindo para praticar backend com Java e Spring Boot. A ideia não é só fazer um CRUD, e sim tratar um problema que aparece em sistema de verdade: concorrência.

## O problema

Imagina que só tem 1 unidade de um produto e duas pessoas tentam comprar ao mesmo tempo. Se o sistema lê o estoque, confere se tem e só depois salva a venda, as duas compras podem enxergar "estoque = 1" e as duas passarem. No fim vendeu 2, mas só tinha 1.

Para evitar isso, a baixa do estoque vai ser feita de forma atômica direto no banco, com `UPDATE ... WHERE estoque >= quantidade`, dentro de uma transação. Ou baixa o estoque e registra o pedido, ou não faz nada.

## Stack

- Java 21 e Spring Boot 3.5
- PostgreSQL 17, rodando com Docker Compose
- Flyway para as migrations
- Swagger para documentar a API
- JUnit nos testes
