package main;

import integracao.TokenValidator;
import integracao.GoogleApiService;
import seguranca.BancoUsuarios;
import seguranca.GeradorSessaoJWT;

public class MainAntes {
    public static void main(String[] args) {
        System.out.println("SEM FACADE");
        String tokenDoGoogle = "mock_token_recebido";

        TokenValidator validador = new TokenValidator();
        GoogleApiService googleApi = new GoogleApiService();
        BancoUsuarios banco = new BancoUsuarios();
        GeradorSessaoJWT jwt = new GeradorSessaoJWT();

        if (validador.validarTokenExterno(tokenDoGoogle)) {
            String email = googleApi.obterDadosPerfil(tokenDoGoogle);
            banco.verificarOuCadastrar(email);
            String tokenFinal = jwt.criarTokenSessao(email);
            System.out.println("Login efetuado! Token da sessão: " + tokenFinal);
        }
    }
}