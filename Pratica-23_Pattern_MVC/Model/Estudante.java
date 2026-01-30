package Model;
public class Estudante {
    private String nome, turma;
    private String matricula, serie;

    public Estudante(Estudante estudante) {
        this.nome = estudante.getNome();
        this.turma = estudante.getTurma();
        this.matricula = estudante.getMatricula();
        this.serie = estudante.getSerie();
    }

    public Estudante(String matricula, String nome, String serie, String turma) {
        this.nome = nome;
        this.turma = turma;
        this.matricula = matricula;
        this.serie = serie;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getTurma() {
        return turma;
    }
    public void setTurma(String turma) {
        this.turma = turma;
    }
    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public String getSerie() {
        return serie;
    }
    public void setSerie(String serie) {
        this.serie = serie;
    }

    
}
