package Exercitando;

public class ProdutoFisico extends Produto implements Calculavel{
    @Override
    public double calcularPrecoFinal() {
        double totalPreco = getPreco() * 0.8;
        System.out.println("R$: " + totalPreco);
        return totalPreco;
    }
}
