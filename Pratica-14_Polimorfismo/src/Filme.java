import java.util.Date;

public class Filme extends Gravacao {
    public String diretor;
    public Date dataDeLancamento;
    public String distribuidor;

    public Filme(int numeroCatalogo, int numeroDeCopias, String titulo, String midia, String diretor,
            Date dataDeLancamento, String distribuidor) {
        super(numeroCatalogo, numeroDeCopias, titulo, midia);
        this.diretor = diretor;
        this.dataDeLancamento = dataDeLancamento;
        this.distribuidor = distribuidor;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Filme{");
        sb.append("diretor=").append(diretor);
        sb.append(", dataDeLancamento=").append(dataDeLancamento);
        sb.append(", distribuidor=").append(distribuidor);
        sb.append('}');
        return sb.toString();
    }
}
