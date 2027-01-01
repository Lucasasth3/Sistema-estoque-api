package br.com.lucas.estoque.pedido;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // O Spring Data monta a consulta pelo nome do método:
    // buscar os pedidos de um produto, do mais novo para o mais antigo.
    List<Pedido> findByProdutoIdOrderByCriadoEmDesc(Long produtoId);
}
