package br.com.lucas.estoque.pedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Dados que a API devolve sobre um pedido.
public record PedidoResposta(
        Long id,
        Long produtoId,
        String nomeProduto,
        int quantidade,
        BigDecimal precoUnitario,
        BigDecimal valorTotal,
        LocalDateTime criadoEm) {

    public static PedidoResposta de(Pedido pedido) {
        return new PedidoResposta(
                pedido.getId(),
                pedido.getProduto().getId(),
                pedido.getProduto().getNome(),
                pedido.getQuantidade(),
                pedido.getPrecoUnitario(),
                pedido.getValorTotal(),
                pedido.getCriadoEm());
    }
}
