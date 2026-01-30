public class Publicacao extends Biblioteca {
    private String titulo;
    private String editor;

    public Publicacao(String editor, String titulo, int numeroCatalogo, int numeroDeCopias) {
        super(numeroCatalogo, numeroDeCopias);
        this.editor = editor;
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Publicacao{");
        sb.append("titulo=").append(titulo);
        sb.append(", editor=").append(editor);
        sb.append('}');
        return sb.toString();
    }
}
