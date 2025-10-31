package service;


import model.*;
import repository.*;


import java.util.List;


public class GestaoService {
public AlunoRepository alunos = new AlunoRepository();
public ProfessorRepository professores = new ProfessorRepository();
public CursoRepository cursos = new CursoRepository();
public TurmaRepository turmas = new TurmaRepository();


public void cadastrarAluno(Aluno a) { alunos.salvar(a); }
public void cadastrarProfessor(Professor p) { professores.salvar(p); }
public void cadastrarCurso(Curso c) { cursos.salvar(c); }
public void criarTurma(Turma t) { turmas.salvar(t); }


public String gerarRelatorioAlunos() {
StringBuilder sb = new StringBuilder();
for (Aluno a : alunos.listar()) sb.append(a.gerarRelatorio()).append("\n");
return sb.toString();
}


public String gerarRelatorioProfessores() {
StringBuilder sb = new StringBuilder();
for (Professor p : professores.listar()) sb.append(p.gerarRelatorio()).append("\n");
return sb.toString();
}


public String gerarRelatorioCursos() {
StringBuilder sb = new StringBuilder();
for (Curso c : cursos.listar()) sb.append(c.gerarRelatorio()).append("\n");
return sb.toString();
}


public String gerarRelatorioTurmas() {
StringBuilder sb = new StringBuilder();
for (Turma t : turmas.listar()) sb.append(t.resumo()).append("\n");
return sb.toString();
}
}