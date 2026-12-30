package br.com.lucas.estoque.comum;

// Exceção própria
// Usar uma exceção com nome claro deixa o código mais fácil de entender
// do que retornar null e torcer para quem chamou lembrar de conferir.
public class ProdutoNaoEncontradoException extends RuntimeException {

    public ProdutoNaoEncontradoException(Long id) {
        super("Produto não encontrado: id " + id);
    }
}
