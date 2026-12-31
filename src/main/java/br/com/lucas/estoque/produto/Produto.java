package br.com.lucas.estoque.produto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal preco;

    @Column(nullable = false)
    private int estoque;

    protected Produto() {
        // exigido pelo JPA
    }

    public Produto(String nome, BigDecimal preco, int estoque) {
        // Um produto só pode existir em estado válido.
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("nome é obrigatório");
        }
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("preço deve ser maior que zero");
        }
        if (estoque < 0) {
            throw new IllegalArgumentException("estoque não pode ser negativo");
        }
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    // Atualiza nome e preço mantendo as mesmas regras do construtor.
    // O estoque não muda por aqui: ele só muda com pedido ou reposição.
    public void atualizarDados(String nome, BigDecimal preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("nome é obrigatório");
        }
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("preço deve ser maior que zero");
        }
        this.nome = nome;
        this.preco = preco;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }
}
