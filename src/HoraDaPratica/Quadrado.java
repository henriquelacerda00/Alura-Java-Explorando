package HoraDaPratica;

public class Quadrado implements Forma{
    private double lado;
    private String nome = "quadrado";

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public double calcularArea() {
        double areaQuadrado = lado * lado;
        return areaQuadrado;
    }
}
