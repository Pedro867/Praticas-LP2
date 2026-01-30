import java.util.Random;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class JogoAdivinhaNumero {

    public JogoAdivinhaNumero() {
        int palpite = 0;
        int tentativas = 0;
        int sorteado;
        String aux = "";

        Scanner entrada = new Scanner(System.in);

        Random geradorDeAleatorios = new Random();
        sorteado = geradorDeAleatorios.nextInt(1000) + 1;
        System.out.println("Número entre 1 e 1000 sorteado!");

        do {
            System.out.printf("\n\n\n\n-----------------\n");
            System.out.println("Número de tentativas: " + tentativas);

            System.out.print("Qual seu palpite: ");
            // palpite = entrada.nextInt();
            aux = JOptionPane.showInputDialog(null, "Digite um numero de 1 a 1000", "Palpite", JOptionPane.DEFAULT_OPTION);
            palpite = Integer.parseInt(aux);

            tentativas++;

            dica(palpite, sorteado, tentativas);
        } while (palpite != sorteado);
    }

    public void dica(int palpite, int numero, int tentativas) {
        String mensagem;
        if (palpite > numero) {
            // System.out.println("Seu palpite é maior que o número sorteado.");
            mensagem = "Seu palpite é maior que o número sorteado.";
        } else {
            if (palpite < numero) {
                // System.out.println("Seu palpite é menor que o número sorteado.");
                mensagem = "Seu palpite é menor que o número sorteado.";
            } else {
                // System.out.println("Parabéns, você acertou! O número era " + numero);
                // System.out.println("Você tentou " + tentativas + " vezes antes de acertar!");
                mensagem = "Parabéns, você acertou! O número era " + numero + "\n";
                mensagem += "Você tentou " + tentativas + " vezes antes de acertar!";
            }
        }
        JOptionPane.showMessageDialog(null, mensagem, "Resultado", JOptionPane.DEFAULT_OPTION);
    }

    public static void main(String[] args) {
        JogoAdivinhaNumero jogo = new JogoAdivinhaNumero();
    }
}