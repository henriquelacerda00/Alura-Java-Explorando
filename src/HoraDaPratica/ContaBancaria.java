package HoraDaPratica;

public class ContaBancaria {
    private int numeroDaConta;
    private double saldo;

    public ContaBancaria(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }
}
