package Model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorDeEstudantes {
    ArrayList<Estudante> estudantes;

    public GerenciadorDeEstudantes() {
        this.estudantes = new ArrayList<>();
        this.carregaDados();
    }

    public void carregaDados() {
		try {
			Scanner leitor = new Scanner(new File("Model/estudantes.csv"));			
			leitor.nextLine(); //Remove cabeçalho.					
			
			while (leitor.hasNextLine()) {
                String[] campos = leitor.nextLine().split(";");
                String matricula = campos[0];
                String nome = campos[1];
                String serie = campos[2];
                String turma = campos[3];
                Estudante temp = new Estudante(matricula, nome, serie, turma);
                this.estudantes.add(temp);
			}
            leitor.close();
            System.out.println("Carregou TUDPOSWIQVCBQQ");

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
			System.err.println(e.getMessage());
		}
    }

    public Estudante getEstudante(int index) {
        return this.estudantes.get(index);
    }

    public int getEstudantesSize() {
        return this.estudantes.size();
    }
}