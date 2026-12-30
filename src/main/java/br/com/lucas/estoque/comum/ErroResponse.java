package br.com.lucas.estoque.comum;

import java.time.LocalDateTime;
import java.util.List;

// Formato único de erro da API, para quem chama sempre
// receber a resposta do mesmo jeito.
public record ErroResponse(
        LocalDateTime instante,
        int status,
        String erro,
        List<String> mensagens) {

    public static ErroResponse de(int status, String erro, List<String> mensagens) {
        return new ErroResponse(LocalDateTime.now(), status, erro, mensagens);
    }
}
