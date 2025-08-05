package Exercitando;

public class TesteProdutoVendavel {
    public static void main(String[] args) {
        ProdutoVendavel produto = new ProdutoVendavel();
        produto.calcularPrecoTotal(4); // aplica 10% de desconto

        ServicoVendavel servico = new ServicoVendavel(5); // 5 horas de serviço
        servico.calcularPrecoTotal(6); // aplica 20% de desconto
    }
}
