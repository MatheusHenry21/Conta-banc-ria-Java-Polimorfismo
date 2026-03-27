public class Conta {
    private double saldo;

    public void depositar(double valor){
        if (valor > 0){
            this.saldo += valor;
        }
    }

    public boolean retirar(double valor){
        if(valor <= saldo && valor > 0) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public void atualizar(double taxaSelic){
        this.saldo *= (1 + taxaSelic);
    }

    public double getSaldo() {
        return saldo;
    }
}