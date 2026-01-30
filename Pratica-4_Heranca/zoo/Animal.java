package zoo;

public class Animal {

    protected int idade;
    protected String nome;

    public Animal(){
        idade = 0;
        nome = "";
    }

    public void emitirSom(){
        System.out.println("bla bla bla");
    }
}