package ListaExercicios;

import java.security.spec.RSAOtherPrimeInfo;

public class Gato extends Animal{

    @Override
    public void emitirSom() {
        System.out.println("Miau");
    }

    public void lamberPata(){
        System.out.println("lambendo pata...");
    }
}
