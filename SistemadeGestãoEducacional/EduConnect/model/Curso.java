package SistemadeGestãoEducacional.EduConnect.model;

public class Curso implements Relatorio{
    private long id;
    private String nome;
    private String codigo;
    private int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public void detalharCurso() {
        System.out.println("\tDetalhes do Curso");
        System.out.println("Nome: " + nome);
        System.out.println("Codigo: " + codigo);
        System.out.println("Carga Horária: " + cargaHoraria + " horas");
    }

    public long getId(){
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    @Override
    public void gerarRelatorio() {
        detalharCurso();;
    }

    public void setId(Long id){
        this.id = id;
    }
}
