package ListaExercicios;

public class ContaBancaria {
    private double saldo = 0;

    public double depositar(double valor){
        if (valor<0){
            System.out.println("Valor não pode ser negativo");

        }else{
            this.saldo += valor;
            System.out.println("Deposito realizado com sucesso.");
            System.out.println("Saldo atual: " + saldo);
        }

        return saldo;
    }

    public double sacar(double valor){
        if(valor>saldo){
            System.out.println("Saldo insuficiente");
        }else {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
            System.out.println("Seu saldo atual é: " + saldo);
        }

        return saldo;
    }

    public void consultarSaldo(){
        System.out.println("Saldo atual: " + saldo);
    }
}
