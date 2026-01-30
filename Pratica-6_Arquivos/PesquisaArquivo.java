
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class PesquisaArquivo {

    public static void main(String[] args) {    
        
        Scanner scanner = new Scanner(System.in);
        String filename = args[0];
        ArrayList<Integer> linhasSelecionadas = new ArrayList<>();
        int contador = 0;

        System.out.println("Digite a palavra que deseja procurar no arquivo: ");
        String palavraProcurada;
        palavraProcurada =  scanner.nextLine();

        try {
            FileReader fr = new FileReader(filename);
            BufferedReader in = new BufferedReader(fr);
            String line = in.readLine();
            while (line != null) {
                contador++;
                if(line.contains(palavraProcurada)){
                    linhasSelecionadas.add(contador);
                }
                line = in.readLine();
            }
            in.close(); // fecha arquivo
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo \"" + filename + "\" não existe.");
        } catch (IOException e) {
            System.out.println("Erro na leitura do arquivo " + filename + ".");
        }
        if (linhasSelecionadas.isEmpty()){
            System.out.println("A palavra " + palavraProcurada + " não foi encontrada no arquivo!");
        } else {
            System.out.println("A palavra " + palavraProcurada + " foi encontrada nas linhas: ");
            for (Integer integer : linhasSelecionadas) {
                System.out.print(integer.intValue() + ", ");
            }
        }
        scanner.close();
    }
}
