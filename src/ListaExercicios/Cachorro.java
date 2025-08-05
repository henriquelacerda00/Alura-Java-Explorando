package ListaExercicios;

public class Cachorro extends Animal{

    @Override
    public void emitirSom() {
        System.out.println("Auau");
    }

    public void abanarRabo(){
        System.out.println("Abanando rabo...");
    }
}
