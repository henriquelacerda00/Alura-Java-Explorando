package ListaExercicios;

public class CarroTeste {
    public static void main(String[] args) {
        ModeloCarro carro = new ModeloCarro();
        carro.definirNomeModelo("Sedan");
        carro.definirPrecos(30000,35000,38000);

        carro.exibirInfo();
    }
}
