package HoraDaPratica;

import java.util.ArrayList;

public class Lista {
    public static void main(String[] args) {
        Elemento fogo = new Elemento("fogo");
        Elemento agua = new Elemento("agua");
        Elemento terra = new Elemento("terra");
        Elemento ar = new Elemento("ar");
        ArrayList<Elemento> elementos = new ArrayList<>();
        elementos.add(fogo);
        elementos.add(agua);
        elementos.add(terra);
        elementos.add(ar);
        elementos.forEach(elemento -> System.out.println(elemento));
    }

}
