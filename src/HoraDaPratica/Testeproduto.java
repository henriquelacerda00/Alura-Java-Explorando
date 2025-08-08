package HoraDaPratica;

import java.util.ArrayList;

public class Testeproduto {
    public static void main(String[] args) {
        ArrayList<Produto> produtos = new ArrayList<>();
        Produto camisa = new Produto("Camisa",50);
        Produto fone = new Produto("Fone",75.50);
        Produto raquete = new Produto("Raquete",100);
        produtos.add(camisa);
        produtos.add(fone);
        produtos.add(raquete);
        ProdutoPerecivel carne = new ProdutoPerecivel("carne",50,"2025-08-08");

        double somaPrecos = 0;

        System.out.println("Tamanho da lista: " + produtos.size());
        System.out.println("Primeiro produto da lista: " + produtos.get(0));
        System.out.println("Preco medio dos produtos");

        for(Produto produto : produtos){
            somaPrecos += produto.getPreco();
        }

        double mediaPrecos = somaPrecos / produtos.size();
        System.out.println("Media dos preços: " + mediaPrecos);


    }
}
