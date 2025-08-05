package ListaExercicios;

public class ContaCorrente extends ContaBancaria {
    private int tarifaMensal = 10;

    public double cobrarTarifaMensal(){
       return sacar(tarifaMensal);
    }
}
