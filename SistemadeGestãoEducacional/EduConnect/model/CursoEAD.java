package SistemadeGestãoEducacional.EduConnect.model;

public class CursoEAD extends Curso{
    private String sala;

    public CursoEAD(String nome, String codigo, int cargaHoraria, String sala) {
        super(nome, codigo, cargaHoraria);
        this.sala = sala;
    }

    @Override
    public void detalharCurso() {
        super.detalharCurso();
        System.out.println("Modalidade: EAD");
        System.out.println("Sala: " + sala);
    }
}