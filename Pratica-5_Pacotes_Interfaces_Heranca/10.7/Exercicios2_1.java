public class Exercicios2_1 {
    public static void main(String[] args) {
        Conta c = new ContaCorrente();
        Tributavel t = new ContaCorrente();
    }
}

interface Conta {
    double getSaldo();

    void deposita(double valor);

    void retira(double valor);

    void atualiza(double taxaSelic);
}

class ContaCorrente implements ContaTributavel {

    public int numero;
    public double saldo;
    public double limite;
    public String nome;

    public void retira(double valor) {
        if (saldo >= valor) {
            this.saldo -= valor;
        }
    }

    public void deposita(double valor) {
        if (saldo + limite <= valor) {
            this.saldo += valor;
        }
    }

    public void atualiza(double taxaSeluic) {
        this.saldo /= taxaSeluic;
    }

    public double calculaTributos() {
        return this.saldo * 0.01;
    }

    public double getSaldo() {
        return saldo;
    }
}

class ContaPoupanca implements ContaTributavel {

    public int numero;
    public double saldo;
    public double limite;
    public String nome;

    public void retira(double valor) {
        if (saldo >= valor) {
            this.saldo -= valor;
        }
    }

    public void deposita(double valor) {
        if (saldo + limite <= valor) {
            this.saldo += valor - 0.1;
        }
    }

    public void atualiza(double taxaSeluic) {
        this.saldo /= taxaSeluic;
    }

    public double calculaTributos() {
        return this.saldo * 0.01;
    }

    public double getSaldo() {
        return saldo;
    }
}

interface ContaTributavel extends Conta, Tributavel {
}
