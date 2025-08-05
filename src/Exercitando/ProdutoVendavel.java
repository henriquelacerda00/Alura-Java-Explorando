package Exercitando;

public class ProdutoVendavel implements Vendavel{
    private double preco = 100.0; // exemplo de preço unitário
    private int desconto;

    @Override
    public double calcularPrecoTotal(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade deve ser positiva.");
            return 0;
        }

        if (quantidade >= 3 && quantidade < 5) {
            desconto = 10;
        } else if (quantidade >= 5) {
            desconto = 15;
        } else {
            desconto = 0;
        }

        double descontoPorcentagem = desconto / 100.0;
        double precoTotal = preco * quantidade * (1 - descontoPorcentagem);

        System.out.println("Preço total com desconto: R$ " + precoTotal);
        return precoTotal;
    }
}
