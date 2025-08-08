package HoraDaPratica;

public class Circulo implements Forma{
    private String nome = "ciculo";
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public double calcularArea() {
        double areaCirculo = Math.PI *(raio * raio);
        return areaCirculo;
    }

}
