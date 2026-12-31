package br.com.lucas.estoque.produto;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

// Parte web de produto: recebe a requisição, chama o service e devolve.
// Nenhuma regra de negócio mora aqui.
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoResponse criar(@Valid @RequestBody CriarProdutoRequest requisicao) {
        Produto produto = service.criar(
                requisicao.nome(), requisicao.preco(), requisicao.estoque());
        return ProdutoResponse.de(produto);
    }

    @GetMapping
    public List<ProdutoResponse> listar() {
        List<ProdutoResponse> resposta = new ArrayList<>();
        for (Produto produto : service.listar()) {
            resposta.add(ProdutoResponse.de(produto));
        }
        return resposta;
    }

    @PutMapping("/{id}")
    public ProdutoResponse atualizar(@PathVariable Long id,
                                     @Valid @RequestBody AtualizarProdutoRequest requisicao) {
        Produto produto = service.atualizar(id, requisicao.nome(), requisicao.preco());
        return ProdutoResponse.de(produto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

    @GetMapping("/{id}")
    public ProdutoResponse buscar(@PathVariable Long id) {
        Produto produto = service.buscar(id);
        return ProdutoResponse.de(produto);
    }
}
