package br.com.lucas.estoque.comum;

import java.time.LocalDateTime;
import java.util.List;

// Formato único de erro da API, para quem chama sempre
// receber a resposta do mesmo jeito.
public record ErroResposta(
        LocalDateTime instante,
        int status,
        String erro,
        List<String> mensagens) {

    public static ErroResposta de(int status, String erro, List<String> mensagens) {
        return new ErroResposta(LocalDateTime.now(), status, erro, mensagens);
    }
}
