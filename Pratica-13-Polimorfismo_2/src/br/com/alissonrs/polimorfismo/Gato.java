package br.com.alissonrs.polimorfismo;

public class Gato extends Mamifero {
    @Override
	public void emitirSom(){
		System.out.println("MIAU!!");
	}

	@Override
	public void mamar() {
		System.out.println("Xuc xuc");
	}
	
	@Override
	public void correr() {
		
	}
}
