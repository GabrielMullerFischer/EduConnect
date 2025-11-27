package SistemadeGestãoEducacional.EduConnect.service;

import SistemadeGestãoEducacional.EduConnect.model.Aluno;
import SistemadeGestãoEducacional.EduConnect.model.Curso;
import SistemadeGestãoEducacional.EduConnect.model.Professor;
import SistemadeGestãoEducacional.EduConnect.model.Turma;
import SistemadeGestãoEducacional.EduConnect.repository.AlunoRepositorio;
import SistemadeGestãoEducacional.EduConnect.repository.CursoRepositorio;
import SistemadeGestãoEducacional.EduConnect.repository.ProfessorRepositorio;
import SistemadeGestãoEducacional.EduConnect.repository.TurmaRepositorio;

public class RelatorioService {
    private AlunoRepositorio alunoRepositorio;
    private ProfessorRepositorio professorRepositorio;
    private CursoRepositorio cursoRepositorio;
    private TurmaRepositorio turmaRepositorio;


    public RelatorioService(AlunoRepositorio alunoRepositorio, ProfessorRepositorio professorRepositorio, CursoRepositorio cursoRepositorio, TurmaRepositorio turmaRepositorio) {
        this.alunoRepositorio = alunoRepositorio;
        this.professorRepositorio = professorRepositorio;
        this.cursoRepositorio = cursoRepositorio;
        this.turmaRepositorio = turmaRepositorio;
    }

    public void gerarRelatorioAlunos() {
        System.out.println("\n - RELATORIO DE ALUNOS - ");
        if (alunoRepositorio.buscarTodos().isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        }
        for (Aluno aluno : alunoRepositorio.buscarTodos()) {
            aluno.gerarRelatorio();
        }
    }

    public void gerarRelatorioProfessores() {
        System.out.println("\n - RELATORIO DE PROFESSORES - ");
        if (professorRepositorio.buscarTodos().isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
        }
        for (Professor professor : professorRepositorio.buscarTodos()) {
            professor.gerarRelatorio();
        }
    }

    public void gerarRelatorioCursos() {
        System.out.println("\n - RELATÓRIO DE CURSOS - ");
        if (cursoRepositorio.buscarTodos().isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
        }
        for (Curso curso : cursoRepositorio.buscarTodos()) {
            curso.gerarRelatorio();
            System.out.println();
        }
    }

    public void gerarRelatorioTurmas() {
        System.out.println("\n - RELATÓRIO DE TURMAS - ");
        if (turmaRepositorio.buscarTodos().isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
        }
        for (Turma turma : turmaRepositorio.buscarTodos()) {
            turma.gerarRelatorio();
            System.out.println();
        }
    }
}
