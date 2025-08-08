package Desafio;

public class Cartao {
    private double limite;

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    public boolean comprar(double valor) {
        if (valor > limite) {
            System.out.println("Limite insuficiente!");
            return false; // compra não aprovada
        } else {
            this.limite -= valor;
            return true; // compra aprovada
        }
    }
}
