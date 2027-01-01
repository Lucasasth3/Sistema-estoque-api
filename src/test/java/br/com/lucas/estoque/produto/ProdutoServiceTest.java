package br.com.lucas.estoque.produto;

import br.com.lucas.estoque.comum.ProdutoNaoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Teste unitário do service: o repository é um mock,
// então o teste não precisa de banco nem de Spring para rodar.
class ProdutoServiceTest {

    private ProdutoRepository produtos;
    private ProdutoService service;

    @BeforeEach
    void preparar() {
        produtos = mock(ProdutoRepository.class);
        service = new ProdutoService(produtos);
    }

    @Test
    void criarProdutoValidoSalvaEDevolveOProduto() {
        // Quando o repository salvar, devolve o próprio produto recebido.
        when(produtos.save(any(Produto.class)))
                .thenAnswer(chamada -> chamada.getArgument(0));

        Produto produto = service.criar("Teclado", new BigDecimal("199.90"), 10);

        assertEquals("Teclado", produto.getNome());
        assertEquals(new BigDecimal("199.90"), produto.getPreco());
        assertEquals(10, produto.getEstoque());
    }

    @Test
    void criarProdutoComPrecoZeroLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.criar("Teclado", BigDecimal.ZERO, 10);
        });
    }

    @Test
    void criarProdutoComEstoqueNegativoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.criar("Teclado", new BigDecimal("199.90"), -1);
        });
    }

    @Test
    void buscarProdutoQueExisteDevolveOProduto() {
        Produto teclado = new Produto("Teclado", new BigDecimal("199.90"), 10);
        when(produtos.findById(1L)).thenReturn(Optional.of(teclado));

        Produto encontrado = service.buscar(1L);

        assertEquals("Teclado", encontrado.getNome());
    }

    @Test
    void buscarProdutoQueNaoExisteLancaExcecao() {
        when(produtos.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProdutoNaoEncontradoException.class, () -> {
            service.buscar(99L);
        });
    }

    @Test
    void atualizarProdutoQueExisteMudaNomeEPreco() {
        Produto teclado = new Produto("Teclado", new BigDecimal("199.90"), 10);
        when(produtos.findById(1L)).thenReturn(Optional.of(teclado));
        when(produtos.save(any(Produto.class)))
                .thenAnswer(chamada -> chamada.getArgument(0));

        Produto atualizado = service.atualizar(1L, "Teclado mecânico", new BigDecimal("249.90"));

        assertEquals("Teclado mecânico", atualizado.getNome());
        assertEquals(new BigDecimal("249.90"), atualizado.getPreco());
        // O estoque não muda na edição.
        assertEquals(10, atualizado.getEstoque());
    }

    @Test
    void atualizarProdutoQueNaoExisteLancaExcecao() {
        when(produtos.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProdutoNaoEncontradoException.class, () -> {
            service.atualizar(99L, "Teclado", new BigDecimal("199.90"));
        });
    }

    @Test
    void excluirProdutoQueExisteRemoveDoRepository() {
        Produto teclado = new Produto("Teclado", new BigDecimal("199.90"), 10);
        when(produtos.findById(1L)).thenReturn(Optional.of(teclado));

        service.excluir(1L);

        verify(produtos).delete(teclado);
    }

    @Test
    void excluirProdutoQueNaoExisteLancaExcecao() {
        when(produtos.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProdutoNaoEncontradoException.class, () -> {
            service.excluir(99L);
        });
    }
}
