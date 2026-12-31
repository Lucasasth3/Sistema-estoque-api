package br.com.lucas.estoque.produto;

import br.com.lucas.estoque.comum.ProdutoNaoEncontradoException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

// A regra de negócio de produto fica aqui.
// O controller (que vem depois) só recebe a requisição e chama o service.
@Service
public class ProdutoService {

    private final ProdutoRepository produtos;

    public ProdutoService(ProdutoRepository produtos) {
        this.produtos = produtos;
    }

    public Produto criar(String nome, BigDecimal preco, int estoque) {
        Produto novoProduto = new Produto(nome, preco, estoque);
        return produtos.save(novoProduto);
    }

    public List<Produto> listar() {
        return produtos.findAll();
    }

    public Produto atualizar(Long id, String nome, BigDecimal preco) {
        Produto produto = buscar(id);
        produto.atualizarDados(nome, preco);
        return produtos.save(produto);
    }

    public void excluir(Long id) {
        Produto produto = buscar(id);
        produtos.delete(produto);
    }

    public Produto buscar(Long id) {
        Optional<Produto> produto = produtos.findById(id);
        if (produto.isEmpty()) {
            throw new ProdutoNaoEncontradoException(id);
        }
        return produto.get();
    }
}
