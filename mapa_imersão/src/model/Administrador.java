package model;


public class Administrador extends Usuario {
public Administrador(String nome, String login, String senha) {
super(nome, login, senha);
}


@Override
public String gerarRelatorio() {
return "Relatório do Administrador: " + nome + "\n";
}
}