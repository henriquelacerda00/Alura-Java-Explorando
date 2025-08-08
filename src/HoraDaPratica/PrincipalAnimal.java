package HoraDaPratica;

public class PrincipalAnimal {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Dulk");

        if(cachorro instanceof Cachorro){
            Animal animal = (Animal) cachorro;
            System.out.println("casting para animal");
        }else{
            System.out.println("Cachorro não é cachorro");
        }
    }
}
