package Exercitando;

public class ConversorTemperaturaPadrao implements ConversorTemperatura{

    @Override
    public double celciusParaFahrenrenit(double tempCelsius) {
        double tempFahrenreint = (tempCelsius * 9 / 5) + 32;
        System.out.println("Temperatura convertidada para F: " + tempFahrenreint);
        return tempFahrenreint;
    }

    @Override
    public double fahrenrenitParaCelcius(double tempFahrent) {
        double tempCelsius = (tempFahrent - 32) * 5 / 9;
        System.out.println("Temperatura convertida para C: " + tempCelsius);
        return tempCelsius;
    }
}
