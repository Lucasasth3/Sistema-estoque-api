package br.com.lucas.estoque.produto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

// Dados que chegam no POST /produtos.
// As anotações conferem os valores antes de o controller ser chamado:
// se algo estiver errado, a API responde 400 sem nem chegar no service.
public record CriarProdutoRequisicao(

        @NotBlank(message = "nome é obrigatório")
        @Size(max = 120, message = "nome deve ter no máximo 120 caracteres")
        String nome,

        @NotNull(message = "preço é obrigatório")
        @DecimalMin(value = "0.01", message = "preço deve ser maior que zero")
        BigDecimal preco,

        @Min(value = 0, message = "estoque não pode ser negativo")
        int estoque) {
}
