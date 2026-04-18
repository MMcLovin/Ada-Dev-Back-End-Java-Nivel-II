package br.gov.caixa.shared.constants;

public class UserMessages {
    // Mensagens para as validações da request
    public static final String PASSWORD_REQUIRED = "É necessário informar uma senha.";
    public static final String USERNAME_REQUIRED = "É necessário informar um nome.";
    public static final String EMAIL_REQUIRED = "É necessário informar um e-mail.";
    public static final String INVALID_EMAIL = "É necessário informar um endereço de email bem formatado.";
    public static final String WEAK_PASSWORD = "A senha deve ter no mínimo 8 caracteres.";

    // Mensagens para validações "negociais"
    public static final String EXISTING_USER = "Já há um usuário cadastrado com o e-mail informado.";
    public static final String INVALID_CREDENTIALS = "O e-mail ou senha informados não são válidos.";
}
