package br.com.lucas.estoque.comum;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

// Transforma as exceções em resposta HTTP.
// Assim o controller não precisa de try/catch em todo método:
// quem lança a exceção é o service, quem traduz é esta classe.
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ProdutoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> tratarProdutoNaoEncontrado(
        ProdutoNaoEncontradoException excecao) {
        ErroResponse erro = ErroResponse.de(404, "Produto não encontrado", List.of(excecao.getMessage()));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarDadosInvalidos(
        MethodArgumentNotValidException excecao) {
        List<String> mensagens = new ArrayList<>();
        for (FieldError erroDoCampo : excecao.getBindingResult().getFieldErrors()) {mensagens.add(erroDoCampo.getField() + ": " + erroDoCampo.getDefaultMessage());
        }
        ErroResponse erro = ErroResponse.de(400, "Dados inválidos", mensagens);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }
}
