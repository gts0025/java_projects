package repository;


import java.util.ArrayList;
import java.util.List;
import model.Turma;


public class TurmaRepository {
private List<Turma> turmas = new ArrayList<>();
public void salvar(Turma t) { turmas.add(t); }
public List<Turma> listar() { return turmas; }
}