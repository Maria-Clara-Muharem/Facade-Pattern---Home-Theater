package main;

import facade.SocialLoginFacade;

public class MainDepois {
    public static void main(String[] args) {
        System.out.println("COM FACADE");
        
        String tokenDoGoogle = "mock_token_recebido"; 

        SocialLoginFacade loginFacade = new SocialLoginFacade();
        try {
            String tokenFinal = loginFacade.autenticarComGoogle(tokenDoGoogle); 
            System.out.println("Login com sucesso. Token: " + tokenFinal);
        } catch (Exception e) {
            System.err.println("Falha na autenticação: " + e.getMessage());
        }
    }
}
