package model;


import java.util.ArrayList;
import java.util.List;


public class Aluno extends Usuario {
private String matricula;
private Curso curso;
private List<Avaliacao> avaliacoes = new ArrayList<>();


public Aluno(String nome, String login, String senha, String matricula, Curso curso) {
super(nome, login, senha);
this.matricula = matricula;
this.curso = curso;
}


public String getMatricula() {
return matricula;
}


public Curso getCurso() {
return curso;
}


public void adicionarAvaliacao(Avaliacao a) {
avaliacoes.add(a);
}


public List<Avaliacao> getAvaliacoes() {
return avaliacoes;
}


@Override
public String gerarRelatorio() {
StringBuilder sb = new StringBuilder();
sb.append("Relatório do Aluno: ").append(nome).append(" (Mat: ").append(matricula).append(")\n");
sb.append("Curso: ").append(curso.getNome()).append("\n");
sb.append("Avaliações:\n");
for (Avaliacao a : avaliacoes) {
sb.append(" - ").append(a.getDescricao()).append(": ").append(a.getNota()).append("\n");
}
return sb.toString();
}
}