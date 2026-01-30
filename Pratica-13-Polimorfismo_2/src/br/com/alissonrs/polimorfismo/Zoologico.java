package br.com.alissonrs.polimorfismo;

import java.util.ArrayList;


public class Zoologico {

	public static void main(String[] args) {
		ArrayList<Mamifero> lista = new ArrayList<>();
		lista.add(new Cachorro("Snoopy"));
		lista.add(new Vaca());
		lista.add(new Gato());

		for (Mamifero mamifero : lista) {
			mamifero.mamar();
			mamifero.emitirSom();
			System.out.println();
		}
	}
	
	

}