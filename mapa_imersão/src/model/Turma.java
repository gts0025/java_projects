package model;


import java.util.ArrayList;
import java.util.List;


public class Turma {
private String codigo;
private Professor professor;
private Curso curso;
private List<Aluno> alunos = new ArrayList<>();


public Turma(String codigo, Professor professor, Curso curso) {
this.codigo = codigo;
this.professor = professor;
this.curso = curso;
}


public String getCodigo() { return codigo; }
public Professor getProfessor() { return professor; }
public Curso getCurso() { return curso; }
public List<Aluno> getAlunos() { return alunos; }


public void adicionarAluno(Aluno a) {
if (!alunos.contains(a)) alunos.add(a);
}


public void removerAluno(Aluno a) {
alunos.remove(a);
}


public String resumo() {
return "Turma " + codigo + " - Curso: " + curso.getNome() + " - Professor: " + professor.getNome() + " - Alunos: " + alunos.size();
}
}