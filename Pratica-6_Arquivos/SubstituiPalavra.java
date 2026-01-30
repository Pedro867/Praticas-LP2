
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class SubstituiPalavra {

    public static void replaceStringInFile(String filePath, String oldString, String newString) throws IOException {
        // Read all bytes from the file
        byte[] bytes = Files.readAllBytes(Paths.get(filePath));

        // Decode the bytes to a String
        String content = new String(bytes, StandardCharsets.UTF_8);

        // Replace all occurrences of the old string with the new string
        content = content.replaceAll(oldString, newString);

        // Write the modified content back to the file
        Files.write(Paths.get(filePath), content.getBytes(StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String filename = args[0];

        System.out.println("Digite a palavra que deseja Procurar no arquivo: ");
        String palavraProcurada = scanner.nextLine();
        System.out.println("Digite a palavra que deseja Substituir no arquivo: ");
        String palavraDesejada = scanner.nextLine();

        try {
            replaceStringInFile(filename, palavraProcurada, palavraDesejada);

            System.out.println("Palavra substituída com sucesso!");
        } catch (Exception e) {
        }

        scanner.close();
    }

}
