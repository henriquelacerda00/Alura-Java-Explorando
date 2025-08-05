package desafios;

public class AlunoNotas {
    private String nome;
    private double somaNotas;
    private int quantidadeNotas;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNotas() {
        return somaNotas;
    }

    public void setNotas(double notas) {
        if(notas>=0 && notas<=10){
            somaNotas += notas;
            quantidadeNotas++;
        }else {
            System.out.println("Apenas notas entre 0 e 10");
        }
    }

    public int getQuantidadeNotas() {
        return quantidadeNotas;
    }

    public double mediaNotas(){
        return somaNotas / quantidadeNotas;
    }

}
