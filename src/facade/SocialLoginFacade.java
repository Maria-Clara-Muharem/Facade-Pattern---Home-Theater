package facade;

import integracao.TokenValidator;
import integracao.GoogleApiService;
import seguranca.BancoUsuarios;
import seguranca.GeradorSessaoJWT;

public class SocialLoginFacade {
    private TokenValidator validador = new TokenValidator();
    private GoogleApiService googleApi = new GoogleApiService();
    private BancoUsuarios banco = new BancoUsuarios();
    private GeradorSessaoJWT jwt = new GeradorSessaoJWT();

    public String autenticarComGoogle(String tokenGoogle) {
        if (!validador.validarTokenExterno(tokenGoogle)) {
            throw new IllegalArgumentException("Token inválido");
        }

        String email = googleApi.obterDadosPerfil(tokenGoogle);
        banco.verificarOuCadastrar(email);
        
        return jwt.criarTokenSessao(email);
    }
}