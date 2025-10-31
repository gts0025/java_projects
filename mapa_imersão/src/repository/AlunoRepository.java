package repository;


import java.util.ArrayList;
import java.util.List;
import model.Aluno;


public class AlunoRepository {
private List<Aluno> alunos = new ArrayList<>();


public void salvar(Aluno a) { alunos.add(a); }
public List<Aluno> listar() { return alunos; }
public Aluno buscarPorMatricula(String mat) {
for (Aluno a : alunos) if (a.getMatricula().equals(mat)) return a;
return null;
}
}