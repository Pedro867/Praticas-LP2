public abstract class Biblioteca {
    protected int numeroCatalogo;
    protected int numeroDeCopias;

    public Biblioteca(int numeroCatalogo, int numeroDeCopias) {
        this.numeroCatalogo = numeroCatalogo;
        this.numeroDeCopias = numeroDeCopias;
    }

    public void adquirir() {

    }

    public void retornar() {

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Biblioteca{");
        sb.append("numeroCatalogo=").append(numeroCatalogo);
        sb.append(", numeroDeCopias=").append(numeroDeCopias);
        sb.append('}');
        return sb.toString();
    }
}
