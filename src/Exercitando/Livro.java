package Exercitando;

public class Livro extends Produto implements Calculavel{

    @Override
    public double calcularPrecoFinal() {
        double totalPreco = getPreco() * 0.9;
        System.out.println("R$: " + totalPreco);
        return totalPreco;
    }
}
