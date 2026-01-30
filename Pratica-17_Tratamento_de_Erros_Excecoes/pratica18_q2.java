public class pratica18_q2 {
    public static void main(String[] args) {
        Conta minhaConta = new Conta();
        try {
            minhaConta.deposita(100);
            minhaConta.setLimite(100);
            minhaConta.saca(1000);
        } catch (ContaException e) {
            e.printStackTrace();
        }
    }
}

class Conta {
    private float saldo;
    private float limite;

    public void deposita(int valor) {
        saldo += valor;
    }

    public void setLimite(int valor) {
        limite = valor;
    }

    public void saca(float valor) throws ContaException {
        if (saldo - valor < 0) {
            throw new ContaException();
        } else {
            saldo -= valor;
        }
    }
}

class ContaException extends Exception {

    @Override
    public String toString() {
        return "Saldo inválido!";
    }

}