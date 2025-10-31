package ui;
Curso sel = service.cursos.listar().get(idx);
Aluno a = new Aluno(nome, login, senha, mat, sel);
service.cadastrarAluno(a);
System.out.println("Aluno cadastrado!");



private static void cadastrarProfessor() {
System.out.print("Nome: "); String nome = sc.nextLine();
System.out.print("Login: "); String login = sc.nextLine();
System.out.print("Senha: "); String senha = sc.nextLine();
System.out.print("Registro: "); String reg = sc.nextLine();
System.out.print("Especialidade: "); String esp = sc.nextLine();
Professor p = new Professor(nome, login, senha, reg, esp);
service.cadastrarProfessor(p);
System.out.println("Professor cadastrado!");
}


private static void cadastrarCurso() {
System.out.print("Nome do curso: "); String nome = sc.nextLine();
System.out.print("Código: "); String codigo = sc.nextLine();
System.out.print("Carga horária: "); int ch = Integer.parseInt(sc.nextLine());
System.out.print("Tipo (1-Presencial, 2-EAD): "); String tipo = sc.nextLine();
Curso c;
if (tipo.equals("1")) {
System.out.print("Sala: "); String sala = sc.nextLine();
c = new CursoPresencial(nome, codigo, ch, sala);
} else {
System.out.print("Plataforma: "); String plat = sc.nextLine();
c = new CursoEAD(nome, codigo, ch, plat);
}
service.cadastrarCurso(c);
System.out.println("Curso cadastrado!");
}


private static void criarTurma() {
System.out.print("Código da turma: "); String cod = sc.nextLine();
System.out.println("Professores disponíveis:");
int i=0;
for (Professor p : service.professores.listar()) System.out.println((i++)+" - " + p.getNome());
System.out.print("Escolha índice do professor: "); int pidx = Integer.parseInt(sc.nextLine());
Professor selP = service.professores.listar().get(pidx);
System.out.println("Cursos disponíveis:"); i=0;
for (Curso c : service.cursos.listar()) System.out.println((i++)+" - " + c.detalharCurso());
System.out.print("Escolha índice do curso: "); int cidx = Integer.parseInt(sc.nextLine());
Curso selC = service.cursos.listar().get(cidx);
Turma t = new Turma(cod, selP, selC);
service.criarTurma(t);
System.out.println("Turma criada!");
}


private static void matricularAluno() {
System.out.println("Alunos:"); int i=0;
for (Aluno a : service.alunos.listar()) System.out.println((i++)+" - " + a.getNome() + " (" + a.getMatricula() + ")");
System.out.print("Escolha índice do aluno: "); int aidx = Integer.parseInt(sc.nextLine());
Aluno selA = service.alunos.listar().get(aidx);
System.out.println("Turmas:"); i=0; for (Turma t : service.turmas.listar()) System.out.println((i++)+" - " + t.resumo());
System.out.print("Escolha índice da turma: "); int tidx = Integer.parseInt(sc.nextLine());
Turma selT = service.turmas.listar().get(tidx);
selT.adicionarAluno(selA);
System.out.println("Aluno matriculado na turma!");
}


private static void registrarAvaliacao() {
System.out.println("Alunos:"); int i=0;
for (Aluno a : service.alunos.listar()) System.out.println((i++)+" - " + a.getNome());
System.out.print("Escolha índice do aluno: "); int aidx = Integer.parseInt(sc.nextLine());
Aluno selA = service.alunos.listar().get(aidx);
System.out.print("Descrição da avaliação: "); String desc = sc.nextLine();
Avaliacao av = new Avaliacao(desc);
System.out.print("Nota (0-10): "); double nota = Double.parseDouble(sc.nextLine());
if (!av.atribuirNota(nota)) System.out.println("Nota inválida. Deve estar entre 0 e 10.");
selA.adicionarAvaliacao(av);
System.out.println("Avaliação registrada!");
}


private static void gerarRelatorios() {
System.out.println("--- Relatórios ---");
System.out.println(service.gerarRelatorioAlunos());
System.out.println(service.gerarRelatorioProfessores());
System.out.println(service.gerarRelatorioCursos());
System.out.println(service.gerarRelatorioTurmas());
}
