public class Software extends Gravacao {
    public int versao;
    public String plataforma;

    public Software(int numeroCatalogo, int numeroDeCopias, String titulo, String midia, int versao,
            String plataforma) {
        super(numeroCatalogo, numeroDeCopias, titulo, midia);
        this.versao = versao;
        this.plataforma = plataforma;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Software{");
        sb.append("versao=").append(versao);
        sb.append(", plataforma=").append(plataforma);
        sb.append('}');
        return sb.toString();
    }
}
