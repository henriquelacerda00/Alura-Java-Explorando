package desafios;

public class ContaBancaria {
    private int numeroDaConta;
    private double saldo;
    private String titular;

    public void setNumeroDaConta(int numeroDaConta) {
        this.numeroDaConta = numeroDaConta;
    }

    public void setSaldo(double saldo) {
        if(saldo>0){
            this.saldo = saldo;
        }else {
            System.out.println("Saldo não pode ser negativo.");
            return;
        }
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }
}
