package Exercitando;

public class CalculadoraSalaRetangular implements CalculoGeometrico{
    @Override
    public double calcularArea(double altura, double largura) {
        double area = altura * largura;
        System.out.println("Area: " + area);
        return area;
    }

    @Override
    public double calcularPerimetro(double altura, double largura) {
        double perimetro = 2 * (altura + largura);
        System.out.println("Perimetro: " + perimetro);
        return perimetro;
    }
}
