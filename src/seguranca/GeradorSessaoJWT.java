package seguranca;

import java.util.UUID;

public class GeradorSessaoJWT {
    public String criarTokenSessao(String email) {
        System.out.println("Gerando token de acesso...");
        return "TOKEN."+ UUID.randomUUID().toString();
    }
}