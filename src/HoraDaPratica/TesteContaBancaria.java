package HoraDaPratica;

import java.util.ArrayList;

public class TesteContaBancaria {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria(1000);
        ContaBancaria conta2 = new ContaBancaria(5500);
        ContaBancaria conta3 = new ContaBancaria(2500);
        ContaBancaria conta4 = new ContaBancaria(3500);
        ArrayList<ContaBancaria> contas = new ArrayList<>();
        contas.add(conta1);
        contas.add(conta2);
        contas.add(conta3);
        contas.add(conta4);
        ContaBancaria contaMaiorSaldo = contas.get(0);
        for(ContaBancaria conta : contas){
            if (conta.getSaldo() > contaMaiorSaldo.getSaldo()){
                contaMaiorSaldo = conta;
            }
        }

        System.out.println("Maior saldo encontrado : " + contaMaiorSaldo.getSaldo() );
    }
}
