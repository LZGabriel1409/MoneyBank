public class Conta {

    String titular;
    double saldo;

    void deposita(double valor) {
        this.saldo += valor;
    }

    boolean saca(double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    double getSaldo() {
        return this.saldo;
    }

    boolean transfere(Conta destino, double valor) {
        if (this.saca(valor)) {
            destino.deposita(valor);
            return true;
        }
        return false;
    }
}