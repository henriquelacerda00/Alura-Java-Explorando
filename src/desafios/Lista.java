package desafios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Lista {
    public static void main(String[] args) {
        ArrayList<Integer> listaInteiros = new ArrayList<Integer>();
        listaInteiros.add(5);
        listaInteiros.add(8);
        listaInteiros.add(2);
        Titulo titulo1 = new Titulo("Avatar");
        Titulo titulo2 = new Titulo("Zorro");
        Titulo titulo3 = new Titulo("Poderoso chefão");
        Titulo titulo4 = new Titulo("O ultimo mestre do ar");
        ArrayList<Titulo> listaTitulos = new ArrayList<>();
        listaTitulos.add(titulo1);
        listaTitulos.add(titulo2);
        listaTitulos.add(titulo3);
        listaTitulos.add(titulo4);
        System.out.println(listaTitulos);
        Collections.sort(listaTitulos);
        System.out.println(listaTitulos);
        Collections.sort(listaInteiros);
        System.out.println("Lista ordenada: " + listaInteiros);

        List lista = new LinkedList<>();
        lista.add(titulo1);
        lista.add(titulo2);
        System.out.println(lista);

        List outraLista = new ArrayList();
        outraLista.add(titulo3);
        outraLista.add(titulo4);
        System.out.println(outraLista);
    }
}
