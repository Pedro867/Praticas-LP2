package zoo;

public class Vaca extends Mamifero {
    private static int contar = 0;
    
    public Vaca() {
        contar++;
    }

    public Vaca(String novoNome){
        contar++;
        this.nome = novoNome;
    }

    //@Override
    public void emitirSom(){
        System.out.println("MUUUUUUUUUUUUUUUH");
    }
}