package HoraDaPratica;

public class ProdutoPerecivel extends Produto{
    private String dataValidade;

    public ProdutoPerecivel(String nome, double preco , String dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    @Override
    public String toString() {
        return "Produto Perecivel: " + getNome() + " data de validade (" + dataValidade + ")" ;
    }
}
