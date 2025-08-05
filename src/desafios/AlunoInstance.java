package desafios;

public class AlunoInstance {
    public static void main(String[] args) {
        Aluno novoAluno = new Aluno();
        novoAluno.nome = "Henrique";
        novoAluno.idade = 25;

        novoAluno.exibirDados();
    }
}
