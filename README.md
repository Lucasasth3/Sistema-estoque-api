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

## O que já foi feito e o que falta

Estou construindo o projeto em partes:

- [x] Estrutura inicial do projeto e configuração
- [x] Docker Compose com o PostgreSQL
- [ ] Modelo de dados (produto e pedido) e migrations com Flyway
- [ ] CRUD de produtos com validação
- [ ] Criação de pedido com baixa de estoque atômica
- [ ] Teste de concorrência: duas compras da última unidade, só uma passa
- [ ] CI com GitHub Actions rodando os testes

## Como rodar

Ainda está no começo, por enquanto só a estrutura está pronta e não tem endpoint nenhum. Para subir o banco:

```bash
cp .env.example .env
docker compose up -d
```

## Limitações por enquanto

- Sem autenticação. O foco aqui é concorrência e transação, login fica para depois se fizer sentido.
- Os endpoints ainda não existem, chegam nas próximas partes.
