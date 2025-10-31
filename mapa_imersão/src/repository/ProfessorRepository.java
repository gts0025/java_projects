package repository;


import java.util.ArrayList;
import java.util.List;
import model.Professor;


public class ProfessorRepository {
private List<Professor> professores = new ArrayList<>();
public void salvar(Professor p) { professores.add(p); }
public List<Professor> listar() { return professores; }
}