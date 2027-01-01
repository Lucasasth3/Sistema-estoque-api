package br.com.lucas.estoque.comum;

// Lançada quando tentam comprar mais do que tem em estoque.
public class EstoqueInsuficienteException extends RuntimeException {

    public EstoqueInsuficienteException(Long produtoId, int quantidadePedida) {
        super("Estoque insuficiente para o produto id " + produtoId
                + ": quantidade pedida " + quantidadePedida);
    }
}
