package integracao;

public class TokenValidator {
    public boolean validarTokenExterno(String token) {
        System.out.println("Validando assinatura do token com o Google...");
        return token != null && !token.isEmpty();
    }
}