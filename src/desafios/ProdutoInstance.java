package desafios;

public class ProdutoInstance {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.setNome("camisa");
        produto.setPreco(100);

        produto.aplicarDesconto(20);

        System.out.println("Preço com desconto : " + produto.getPreco());
    }
}
