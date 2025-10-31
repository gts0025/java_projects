

class Pessoa {
    protected String nome;

    // __init__
    public Pessoa(String nome){
        this.nome = nome;
    }

     public String PegarNome(){
        return this.nome;
    }

    // getter
     public void MudarNome(String nome){
        this.nome = nome;
    }

    // setter
    public void apresentacao(){
        System.out.println(" \nola! meu nome é "+nome);
    }
}


class Professor extends Pessoa{
    private String disciplina;
    

    // __init__
    public Professor(String nome, String disciplina){
        super(nome);
        this.disciplina = disciplina;

    }

    // getters
   
    public String PegarDisciplina(){
        return this.disciplina;
    }


    // settters

    public void MudarDisciplina(String disciplina){
        this.disciplina = disciplina;
    }

     public void apresentacao(){
        System.out.println("Oi! meu nome é "+ nome + " sou professor de " + disciplina);
       
    }
}


interface Avaliado {
    void avaliarDesempenho();
}

class Aluno extends Pessoa implements Avaliado{
    private String curso;
    private int matricula;
    

    // __init__
    public Aluno(String nome, String curso, int matricula){
        super(nome);
        this.matricula = matricula;
        this.curso = curso;

    }

    // getters
   
    public String Pegarcurso(){
        return this.curso;
    }

    public int PegarMatricula(){
        return this.matricula;
    }


    // settters

    public void MudarCurso(String curso){
        this.curso = curso;
    }

    public void MudarMatricula(int matricula){
        this.matricula = matricula;
    }

   
    public void apresentacao(){
        System.out.println("Oi! meu nome é " + nome + " sou estudante de " + curso);
        
    }

    public void avaliarDesempenho(){
        System.out.println("eu tirei boas notas durandote o priemiro semestre de " + this.curso);
    }
}





public class App {  
    public static void main(String[] args) throws Exception {
        Aluno aluno = new Aluno("gui", "ADS", 123);
        aluno.avaliarDesempenho();
    }

}
