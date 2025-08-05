package Exercitando;

public class TesteConversorTemperatura {
    public static void main(String[] args) {
        ConversorTemperaturaPadrao conversor = new ConversorTemperaturaPadrao();
        conversor.celciusParaFahrenrenit(55);
        conversor.fahrenrenitParaCelcius(131.0);
    }
}
