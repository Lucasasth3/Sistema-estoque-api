package br.com.lucas.estoque.pedido;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

// Parte web de pedido: recebe a requisição, chama o service e devolve.
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResposta criar(@Valid @RequestBody CriarPedidoRequisicao requisicao) {
        Pedido pedido = service.criar(requisicao.produtoId(), requisicao.quantidade());
        return PedidoResposta.de(pedido);
    }

    @GetMapping("/produto/{produtoId}")
    public List<PedidoResposta> listarPorProduto(@PathVariable Long produtoId) {
        List<PedidoResposta> resposta = new ArrayList<>();
        for (Pedido pedido : service.listarPorProduto(produtoId)) {
            resposta.add(PedidoResposta.de(pedido));
        }
        return resposta;
    }
}
