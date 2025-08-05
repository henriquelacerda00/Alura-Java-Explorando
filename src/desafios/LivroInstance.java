package desafios;

public class LivroInstance {
    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.setAutor("Henrique");
        livro.setTitulo("Java");

        livro.exibirDetalhes();
    }
}
