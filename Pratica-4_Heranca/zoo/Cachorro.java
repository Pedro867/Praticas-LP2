package zoo;

public class Cachorro extends Mamifero {
    private static int contar = 0;
    
    public Cachorro() {
        contar++;
    }

    public Cachorro(String novoNome){
        contar++;
        this.nome = novoNome;
    }

    //@Override
    public void emitirSom(){
        System.out.println("AU AU AU");
    }
}