package HoraDaPratica;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        Pessoa henrique = new Pessoa();
        henrique.setNome("Henrique");
        henrique.setIdade(25);
        Pessoa rose = new Pessoa();
        rose.setNome("Rose");
        rose.setIdade(31);
        Pessoa sergio = new Pessoa();
        sergio.setNome("Sergio");
        sergio.setIdade(50);
        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();
        listaDePessoas.add(henrique);
        listaDePessoas.add(rose);
        listaDePessoas.add(sergio);

        System.out.println(listaDePessoas.size());
        System.out.println(listaDePessoas.get(0));
        System.out.println(listaDePessoas);


    }
}
