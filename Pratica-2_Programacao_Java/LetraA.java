import java.util.Scanner;

public class LetraA {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um numero de 5 digitos: ");
        int numero = scanner.nextInt();
        int resto, contador = 10000;
        System.out.println();

        for (int i = 0; i < 5; i++) {
            resto = numero / contador;
            numero %= contador;
            System.out.printf("%d   ", resto);
            contador /= 10;
        }
    }
}