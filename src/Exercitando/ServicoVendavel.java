package Exercitando;

public class ServicoVendavel implements Vendavel{
    private double valorHora = 50.0;
    private int horasTrabalhadas;
    private int desconto;

    public ServicoVendavel(int horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularPrecoTotal(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade deve ser positiva.");
            return 0;
        }

        if (quantidade >= 3 && quantidade < 5 && horasTrabalhadas > 2) {
            desconto = 10;
        } else if (quantidade > 5 && horasTrabalhadas > 4) {
            desconto = 20;
        } else {
            desconto = 0;
        }

        double descontoPorcentagem = desconto / 100.0;
        double precoTotal = valorHora * horasTrabalhadas * quantidade * (1 - descontoPorcentagem);

        System.out.println("Preço total com desconto: R$ " + precoTotal);
        return precoTotal;
    }
}
