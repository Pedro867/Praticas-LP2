import java.io.*;
import java.util.ArrayList;

public class Pratica8_1 {
    public static void main(String[] args) {
        GerenciadorDeContas g = new GerenciadorDeContas();
        g.leArquivo();
    }
}

class Conta {
    protected int id;
    protected String nome;
    protected float saldo;

    public Conta() {
    }

    public Conta(int id, String nome, float saldo) {
        this.id = id;
        this.nome = nome;
        this.saldo = saldo;
    }

    public float verificaSaldo() {
        return saldo;
    }

    public void deposita(double valor) {
        saldo += valor;
    }

    public boolean retira(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        } else {
            return false;
        }
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return id + ", " + nome + ", " + saldo + ", " + ", " + ", ";
    }
}

class ContaEspecial extends Conta {
    private float limite;

    public ContaEspecial() {
    }

    public ContaEspecial(int id, String nome, float saldo, float limite) {
        super(id, nome, saldo);
        this.limite = limite;
    }

    public boolean retira(double valor) {
        if (valor <= saldo + limite) {
            this.saldo -= valor;
            return true;
        } else {
            return false;
        }
    }

    public float verificaSaldo() {
        return saldo + limite;
    }

    @Override
    public String toString() {
        return id + ", " + nome + ", " + saldo + ", " + limite + ", ";
    }
}

class ContaPoupanca extends Conta {
    private float rendimento;

    public ContaPoupanca() {
    }

    public ContaPoupanca(int id, String nome, float saldo, float rendimento) {
        super(id, nome, saldo);
        this.rendimento = rendimento;
    }

    public float calculaTributos() {
        return this.saldo * rendimento / 100;
    }

    @Override
    public String toString() {
        return id + ", " + nome + ", " + saldo + ", " + ", " + rendimento;
    }

}

class GerenciadorDeContas {

    int tipo; 
    ArrayList<Conta> contas = new ArrayList<>();
    ArrayList<ContaEspecial> contasE = new ArrayList<>();
    ArrayList<ContaPoupanca> contasP = new ArrayList<>();

    public void leArquivo() {
        try {
            File f = new File("contas.csv");
            Object o;
            while ((tipo = validaTipo(leObjeto(f))) != -1) {
                switch (tipo) {
                    case 1:
                        contas.add(leObjeto(f));
                        break;
                    case 2:
                        contaE++;
                        break;
                    case 3:
                        contaP++;
                        break;

                    default:
                        break;
                }
            }
            System.out.println("Tipos: ");
            System.out.println("Conta: " + conta);
            System.out.println("Conta Especial: " + contaE);
            System.out.println("Conta Poupança: " + contaP);
        } catch (Exception e) {
            System.out.println("Burro");
        }
    }

    private Object leObjeto(File f) {
        Object o = null;
        try {
            FileInputStream fos = new FileInputStream(f);
            ObjectInputStream os = new ObjectInputStream(fos);
            o = os.readObject();
            os.close();
        } catch (IOException e) {
            System.out.println("Erro ao abrir arquivo.");
        } catch (ClassNotFoundException ce) {
            System.out.println("Objeto não encontrado.");
        }
        return o;
    }

    public int validaTipo(Object o) {
        int tipo = 0;
        if (o.equals(new Conta())) {
            tipo = 1;
        }
        if (o.equals(new ContaEspecial())) {
            tipo = 2;
        }
        if (o.equals(new ContaPoupanca())) {
            tipo = 3;
        }
        return tipo;
    }
}