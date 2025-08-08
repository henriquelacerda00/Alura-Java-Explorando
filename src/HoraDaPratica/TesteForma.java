package HoraDaPratica;

import java.util.ArrayList;

public class TesteForma {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(5);
        Quadrado quadrado = new Quadrado(8);
        ArrayList<Forma> formas = new ArrayList<>();
        formas.add(circulo);
        formas.add(quadrado);

        for(Forma forma : formas){
            System.out.println("Area do " + forma.getNome() + ": " + forma.calcularArea());
        }
    }
}
