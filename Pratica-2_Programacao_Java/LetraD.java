import java.util.Scanner;

public class LetraD {
    public static void main(String[] args) {
        float peso, altura, imc;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite seu peso em quilogramas: ");
        peso = entrada.nextFloat();
        System.out.print("Digite sua altura em metros: ");
        altura = entrada.nextFloat();
        imc = peso/(altura*altura);
        System.out.println("Seu IMC = " + imc);
        System.out.println();
        System.out.println("Valores IMC");
        System.out.println("MAGREZA\tMENOR QUE 18,5");
        System.out.println("NORMAL\tENTRE 18,5 E 24,9");
        System.out.println("SOBREPESO\tENTRE 25,0, 29,9");
        System.out.println("OBESIDADE\t30,0 OU MAIOR.");
    }
}
