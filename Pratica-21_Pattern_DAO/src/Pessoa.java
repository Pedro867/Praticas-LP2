public class Pessoa {
    private String nome, email, senha, cargo, turma, setor;
    private int matricula;

    

    public Pessoa(int matricula, String nome, String email, String senha, String cargo, String turma, String setor) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cargo = cargo;
        this.turma = turma;
        this.setor = setor;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String toStringSimplificado() {
        return matricula + ";" + nome + ";" + email;
    }

    @Override
    public String toString() {
        return matricula + ";" + nome + ";" + email + ";" + senha + ";" + cargo + ";" + turma + ";" + setor;
    }
}