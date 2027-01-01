package br.com.lucas.estoque.pedido;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

// Dados que chegam no POST /pedidos: qual produto e quantos.
public record CriarPedidoRequisicao(

        @NotNull(message = "produtoId é obrigatório")
        Long produtoId,

        @Min(value = 1, message = "quantidade deve ser maior que zero")
        int quantidade) {
}
