package Exercitando;

public class TesteProduto {
    public static void main(String[] args) {
        Livro livro = new Livro();
        ProdutoFisico produtoFisico = new ProdutoFisico();
        livro.setPreco(100);
        produtoFisico.setPreco(100);
        livro.calcularPrecoFinal();
        produtoFisico.calcularPrecoFinal();
    }
}
