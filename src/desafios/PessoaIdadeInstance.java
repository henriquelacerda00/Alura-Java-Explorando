package desafios;

public class PessoaIdadeInstance {
    public static void main(String[] args) {
        IdadePessoa pessoa = new IdadePessoa();
        pessoa.setNome("Henrique");
        pessoa.setIdade(17);

        pessoa.verificarIdade(pessoa.getIdade());
    }
}
