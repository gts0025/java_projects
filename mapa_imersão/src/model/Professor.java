package model;


public class Professor extends Usuario {
private String registro;
private String especialidade;


public Professor(String nome, String login, String senha, String registro, String especialidade) {
super(nome, login, senha);
this.registro = registro;
this.especialidade = especialidade;
}


public String getRegistro() {
return registro;
}


public String getEspecialidade() {
return especialidade;
}


@Override
public String gerarRelatorio() {
return "Relatório do Professor: " + nome + " (Registro: " + registro + ") - Especialidade: " + especialidade + "\n";
}
}