import java.util.Scanner;

public class pratica18 {
    public static void main(String[] args) {
        CalculadoraDePares calculadoraDePares = new CalculadoraDePares();
        Scanner scanner = new Scanner(System.in);
        int numero1, numero2;

        System.out.println("Digite o primeiro número:");
        numero1 = scanner.nextInt();
        System.out.println("Digite o segundo número:");
        numero2 = scanner.nextInt();

        try {
            System.out.println("Soma: " + calculadoraDePares.somar(numero1, numero2));
            System.out.println("Subtração: " + calculadoraDePares.subtrair(numero1, numero2));
            System.out.println("Multipicação: " + calculadoraDePares.multiplicar(numero1, numero2));
            System.out.println("Divisão: " + calculadoraDePares.dividir(numero1, numero2));
        } catch (NaoParException e) {
            e.printStackTrace();
        }
    }
}

class CalculadoraDePares {

    public int somar(int x, int y) throws NaoParException {
        if (x % 2 != 0) {
            throw new NaoParException(x);
        }
        if (y % 2 != 0) {
            throw new NaoParException(y);
        }
        return x + y;
    }

    public int subtrair(int x, int y) throws NaoParException {
        if (x % 2 != 0) {
            throw new NaoParException(x);
        }
        if (y % 2 != 0) {
            throw new NaoParException(y);
        }
        return x - y;
    }

    public int multiplicar(int x, int y) throws NaoParException {
        if (x % 2 != 0) {
            throw new NaoParException(x);
        }
        if (y % 2 != 0) {
            throw new NaoParException(y);
        }
        return x * y;
    }

    public int dividir(int x, int y) throws NaoParException {
        if (x % 2 != 0) {
            throw new NaoParException(x);
        }
        if (y % 2 != 0) {
            throw new NaoParException(y);
        }
        return x / y;
    }

}

class NaoParException extends Exception {
    int naoPar;

    public NaoParException(int valor) {
        naoPar = valor;
    }

    @Override
    public String toString() {
        return "Numeo " + naoPar + " não é par!";
    }
}