package br.com.lucas.estoque.produto;

import java.math.BigDecimal;

// Dados que a API devolve. Separar da entidade evita expor
// a classe do banco direto para quem chama a API.
public record ProdutoResposta(Long id, String nome, BigDecimal preco, int estoque) {

    public static ProdutoResposta de(Produto produto) {
        return new ProdutoResposta(
                produto.getId(),
                produto.getNome(),
                produto.getPreco(),
                produto.getEstoque());
    }
}
