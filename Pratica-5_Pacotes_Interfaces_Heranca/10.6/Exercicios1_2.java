public class Exercicios1_2 {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente();
        cc.deposita(100);
        Tributavel t = cc;
        System.out.println(t.calculaTributos());
    }
}

interface Tributavel {
    double calculaTributos();
}

class Conta {
    public int numero;
    public double saldo;
    public double limite;
    public String nome;

    public boolean saca(double valor) {
        if (saldo >= valor) {
            this.saldo -= valor;
            return true;
        } else {
            return false;
        }
    }

    public void deposita(double valor) {
        if (saldo + limite <= valor) {
            this.saldo += valor;
        }
    }

    public boolean transfere(Conta destino, double valor) {
        if (valor > 0) {

            destino.deposita(valor);
            return true;

        } else if (valor < 0) {

            destino.saca(valor);
            return true;

        } else {
            return false;
        }
    }
}

class ContaCorrente extends Conta implements Tributavel {
    // outros atributos e metodos
    public double calculaTributos() {
        return this.saldo * 0.01;
    }
}

class SeguroDeVida implements Tributavel {
    public double calculaTributos() {
        return 42;
    }
}
