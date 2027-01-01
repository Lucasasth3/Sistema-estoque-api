package br.com.lucas.estoque.produto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

// O Spring Data gera a implementação desta interface sozinho.
// Com ela já temos save, findById, findAll, delete etc. prontos.
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    
    @Modifying
    @Query("UPDATE Produto p SET p.estoque = p.estoque - :quantidade " +
            "WHERE p.id = :id AND p.estoque >= :quantidade")
    int baixarEstoque(@Param("id") Long id, @Param("quantidade") int quantidade);
}
