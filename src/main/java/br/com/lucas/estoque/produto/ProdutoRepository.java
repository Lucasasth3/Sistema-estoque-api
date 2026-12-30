package br.com.lucas.estoque.produto;

import org.springframework.data.jpa.repository.JpaRepository;

// O Spring Data gera a implementação desta interface sozinho.
// Com ela já temos save, findById, findAll, delete etc. prontos.
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
