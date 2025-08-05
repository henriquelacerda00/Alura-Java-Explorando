package desafios;

public class MusicaInstance {
    public static void main(String[] args) {
        Musica minhaMusica = new Musica();
        minhaMusica.titulo = "O sol";
        minhaMusica.artista = "Jota quest";
        minhaMusica.anoLancamento = 2006;

        minhaMusica.exibirFichaTecnica();
        minhaMusica.avaliarMusica(7);
        minhaMusica.avaliarMusica(9);
        minhaMusica.avaliarMusica(8.5);

        System.out.println(String.format("Média das avaliações: %.2f",minhaMusica.exibirMediaDeAvaliacoes()));
    }
}
