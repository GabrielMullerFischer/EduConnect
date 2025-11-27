package SistemadeGestãoEducacional.EduConnect;

import SistemadeGestãoEducacional.EduConnect.model.Administrador;
import SistemadeGestãoEducacional.EduConnect.model.Aluno;
import SistemadeGestãoEducacional.EduConnect.model.Avaliacao;
import SistemadeGestãoEducacional.EduConnect.model.Curso;
import SistemadeGestãoEducacional.EduConnect.model.CursoEAD;
import SistemadeGestãoEducacional.EduConnect.model.CursoPresencial;
import SistemadeGestãoEducacional.EduConnect.model.Professor;
import SistemadeGestãoEducacional.EduConnect.model.Turma;
import SistemadeGestãoEducacional.EduConnect.repository.AdministradorRepositorio;
import SistemadeGestãoEducacional.EduConnect.repository.AlunoRepositorio;
import SistemadeGestãoEducacional.EduConnect.repository.CursoRepositorio;
import SistemadeGestãoEducacional.EduConnect.repository.ProfessorRepositorio;
import SistemadeGestãoEducacional.EduConnect.repository.TurmaRepositorio;
import SistemadeGestãoEducacional.EduConnect.service.RelatorioService;
import SistemadeGestãoEducacional.EduConnect.service.MatriculaService;
import SistemadeGestãoEducacional.EduConnect.service.TurmaService;
import SistemadeGestãoEducacional.EduConnect.ui.MenuUI;

public class Main {
 public static void main(String[] args) {
        AlunoRepositorio alunoRepositorio = new AlunoRepositorio();
        ProfessorRepositorio professorRepositorio = new ProfessorRepositorio();
        CursoRepositorio cursoRepositorio = new CursoRepositorio();
        TurmaRepositorio turmaRepositorio = new TurmaRepositorio();
        AdministradorRepositorio administradorRepositorio = new AdministradorRepositorio();

        TurmaService turmaService = new TurmaService(turmaRepositorio, alunoRepositorio);
        RelatorioService relatorioService = new RelatorioService(alunoRepositorio, professorRepositorio, cursoRepositorio, turmaRepositorio);
        MatriculaService matriculaService = new MatriculaService(alunoRepositorio);
        
        MenuUI menuUI = new MenuUI(turmaService, relatorioService, matriculaService, alunoRepositorio, professorRepositorio, cursoRepositorio, administradorRepositorio, turmaRepositorio);

        System.out.println("Populando sistema com dados iniciais...");
        
        Curso cursoCC = new CursoPresencial("Ciência da Computação", "CC01", 3200, "Sala B101");
        cursoRepositorio.salvar(cursoCC);
        Curso cursoSI = new CursoEAD("Sistemas de Informação", "SI01", 3000, "Plataforma EduConnect");
        cursoRepositorio.salvar(cursoSI);

        Professor profCarlos = new Professor("Dr. Carlos Andrade", "candrade", "senha1", "Inteligência Artificial", "P98765");
        professorRepositorio.salvar(profCarlos);
        Professor profJoana = new Professor("Dra. Joana Martins", "jmartins", "senha2", "Banco de Dados", "P12345");
        professorRepositorio.salvar(profJoana);

        Aluno alunoJoao = new Aluno("João Silva", "jsilva", "senha3", "2500000", cursoCC);
        Avaliacao avaliacaoJoao = new Avaliacao("Prova 1 de IA");
        avaliacaoJoao.atribuirNota(8.5);
        alunoJoao.adicionarAvaliacao(avaliacaoJoao);
        alunoRepositorio.salvar(alunoJoao);
        
        Aluno alunoMaria = new Aluno("Maria Souza", "msouza", "senha4", "2500001", cursoSI);
        Avaliacao avaliacaoMaria = new Avaliacao("Trabalho 1 de BD");
        avaliacaoMaria.atribuirNota(10.0);
        alunoMaria.adicionarAvaliacao(avaliacaoMaria);
        alunoRepositorio.salvar(alunoMaria);

        Aluno alunoPedro = new Aluno("Pedro Costa", "pcosta", "senha5", "2500002", cursoSI);
        alunoRepositorio.salvar(alunoPedro);

        Administrador admin = new Administrador("Admin", "admin", "admin", "Coordenador");
        administradorRepositorio.salvar(admin);

        Turma turmaIA = new Turma("IA2024-1", cursoCC, profCarlos);
        turmaRepositorio.salvar(turmaIA);

        turmaService.matricularAlunoEmTurma(alunoJoao.getMatricula(), turmaIA.getCodigo());

        Turma turmaBD = new Turma("BD2024-1", cursoSI, profJoana);
        turmaRepositorio.salvar(turmaBD);

        turmaService.matricularAlunoEmTurma(alunoMaria.getMatricula(), turmaBD.getCodigo());
        turmaService.matricularAlunoEmTurma(alunoPedro.getMatricula(), turmaBD.getCodigo());
        
        System.out.println("\n - CREDENCIAIS DE TESTE - ");
        System.out.println("Administrador -> Login: admin | Senha: admin");
        System.out.println("Professor -> Login: candrade | Senha: senha1");
        System.out.println("Aluno -> Login: jsilva | Senha: senha3");
        System.out.println("Codigo cursos: CC01 - SI01");

        System.out.println("Dados carregados. Iniciando menu...");

        //Chama o menu de interação
        menuUI.exibirMenu();
    }
}
