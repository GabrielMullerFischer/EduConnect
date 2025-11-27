package SistemadeGestãoEducacional.EduConnect.model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private long id;
    private String codigo;
    private Curso curso;
    private Professor professor;
    private List<Aluno> alunos;

    public Turma(String codigo, Curso curso, Professor professor) {
        this.codigo = codigo;
        this.curso = curso;
        this.professor = professor;
        this.alunos = new ArrayList<>();
    }

    public void mostrarResumo() {
        System.out.println("\tResumo da Turma: " + this.codigo);
        System.out.println("ID: " + this.id);
        System.out.println("Curso: " + this.curso.getNome());
        System.out.println("Professor: " + this.professor.getNome());
        System.out.println("Quantidade de Alunos: " + this.alunos.size());
        System.out.println("Lista de Alunos Matriculados:");
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno matriculado.");
        } else {
            for (Aluno aluno : this.alunos) {
                System.out.println("\t - " + aluno.getNome() + " - Matricula: " + aluno.getMatricula());
            }
        }
        System.out.println("\n");
    }

    public void addAluno(Aluno aluno){
        alunos.add(aluno);
    }

    public void removeAluno(String nome){
        boolean removido = alunos.removeIf(aluno -> aluno.getNome() != null && aluno.getNome().equalsIgnoreCase(nome));

        if(removido){
            System.out.println("O aluno " + nome + " foi removido da turma");
        }else{
            System.out.println("O aluno " + nome + " não foi encontrado, por favor verifique se o nome foi digitado corretamente");
        }
    }

    public void gerarRelatorio() {
        System.out.println("\n\n - Relatorio do Professor - ");
        System.out.println("ID: " + this.id);
        System.out.println("Codigo: " + this.codigo);
        System.out.println("Curso: " + this.curso.getNome());
        System.out.println("Professor: " + this.professor.getNome());
        System.out.println("Quantidade de Alunos: " + this.alunos.size());
        for (Aluno aluno : this.alunos) {
                System.out.println("\t - " + aluno.getNome() + " - Matricula: " + aluno.getMatricula());
        }
    }

    public long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public Curso getCurso() {
        return curso;
    }

    public Professor getProfessor() {
        return professor;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void setId(Long id){
        this.id = id;
    }
}
