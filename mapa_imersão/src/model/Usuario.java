package model;


public abstract class Usuario implements autenticacao.Autenticavel {
protected String nome;
protected String login;
protected String senha;


public Usuario(String nome, String login, String senha) {
this.nome = nome;
this.login = login;
this.senha = senha;
}


public String getNome() {
return nome;
}


public String getLogin() {
return login;
}


public abstract String gerarRelatorio();


@Override
public boolean autenticar(String login, String senha) {
return this.login.equals(login) && this.senha.equals(senha);
}
}