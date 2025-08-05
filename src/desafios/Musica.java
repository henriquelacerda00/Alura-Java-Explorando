package desafios;

public class Musica {
    String titulo;
    String artista;
    int anoLancamento;
    double avaliacao;
    int numeroDeAvaliacoes;

    void exibirFichaTecnica(){
        System.out.println(titulo);
        System.out.println(artista);
        System.out.println(anoLancamento);

    }

    void avaliarMusica(double nota){
        avaliacao += nota;
        numeroDeAvaliacoes++;
    }

    double exibirMediaDeAvaliacoes(){
        return avaliacao / numeroDeAvaliacoes;

    }
}
