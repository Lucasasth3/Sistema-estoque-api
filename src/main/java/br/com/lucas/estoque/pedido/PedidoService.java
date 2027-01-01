package br.com.lucas.estoque.pedido;

import br.com.lucas.estoque.comum.EstoqueInsuficienteException;
import br.com.lucas.estoque.comum.ProdutoNaoEncontradoException;
import br.com.lucas.estoque.produto.Produto;
import br.com.lucas.estoque.produto.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

// Regra de negócio do pedido: baixar o estoque e registrar a compra
// precisam acontecer juntos, ou não acontecer nenhum dos dois.
@Service
public class PedidoService {

    private final PedidoRepository pedidos;
    private final ProdutoRepository produtos;

    public PedidoService(PedidoRepository pedidos, ProdutoRepository produtos) {
        this.pedidos = pedidos;
        this.produtos = produtos;
    }

    // @Transactional: se qualquer parte der erro, o banco desfaz tudo
    // o que foi feito neste método. Não fica estoque baixado sem pedido,
    // nem pedido registrado sem baixa.
    @Transactional
    public Pedido criar(Long produtoId, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("quantidade deve ser maior que zero");
        }

        Optional<Produto> produtoEncontrado = produtos.findById(produtoId);
        if (produtoEncontrado.isEmpty()) {
            throw new ProdutoNaoEncontradoException(produtoId);
        }
        Produto produto = produtoEncontrado.get();

        int linhasAlteradas = produtos.baixarEstoque(produtoId, quantidade);
        if (linhasAlteradas == 0) {
            throw new EstoqueInsuficienteException(produtoId, quantidade);
        }

        Pedido pedido = new Pedido(produto, quantidade, produto.getPreco());
        return pedidos.save(pedido);
    }

    public List<Pedido> listarPorProduto(Long produtoId) {
        return pedidos.findByProdutoIdOrderByCriadoEmDesc(produtoId);
    }
}
