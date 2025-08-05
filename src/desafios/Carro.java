package desafios;

public class Carro {
    String modelo;
    int ano;
    String cor;


    void exibirFichaTecnica(){
        System.out.println(modelo);
        System.out.println(ano);
        System.out.println(cor);
    }

    int calcularIdadeDoCarro(){
        int anoAtual = 2025;
        return anoAtual - ano;
    }
}
