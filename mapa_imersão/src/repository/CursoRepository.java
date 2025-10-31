package repository;


import java.util.ArrayList;
import java.util.List;
import model.Curso;


public class CursoRepository {
private List<Curso> cursos = new ArrayList<>();
public void salvar(Curso c) { cursos.add(c); }
public List<Curso> listar() { return cursos; }
}