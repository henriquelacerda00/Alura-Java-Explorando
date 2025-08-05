package desafios;

public class AlunoNotasInstance {
    public static void main(String[] args) {
        AlunoNotas aluno = new AlunoNotas();
        aluno.setNome("Henrique");
        aluno.setNotas(10);
        aluno.setNotas(10);
        aluno.setNotas(10);


        System.out.println("Media das notas : " + aluno.mediaNotas());
    }
}
