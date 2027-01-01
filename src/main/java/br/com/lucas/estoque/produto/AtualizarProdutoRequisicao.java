package br.com.lucas.estoque.produto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

// Dados que chegam no PUT /produtos/{id}.
// Só nome e preço: o estoque muda por pedido ou reposição, não por edição.
public record AtualizarProdutoRequisicao(

        @NotBlank(message = "nome é obrigatório")
        @Size(max = 120, message = "nome deve ter no máximo 120 caracteres")
        String nome,

        @NotNull(message = "preço é obrigatório")
        @DecimalMin(value = "0.01", message = "preço deve ser maior que zero")
        BigDecimal preco) {
}
