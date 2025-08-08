package Desafio;

public class Compra implements Comparable<Compra> {
    private String produto;
    private double valor;

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    @Override
    public String toString() {
        return produto + " - R$ " + valor;
    }

    @Override
    public int compareTo(Compra compra) {
        return Double.compare(valor, compra.valor);
    }
}
