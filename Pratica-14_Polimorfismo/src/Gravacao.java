public class Gravacao extends Biblioteca {
    protected String titulo;
    protected String midia;

    public Gravacao(int numeroCatalogo, int numeroDeCopias, String titulo, String midia) {
        super(numeroCatalogo, numeroDeCopias);
        this.titulo = titulo;
        this.midia = midia;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Gravacao{");
        sb.append("titulo=").append(titulo);
        sb.append(", midia=").append(midia);
        sb.append('}');
        return sb.toString();
    }
}
