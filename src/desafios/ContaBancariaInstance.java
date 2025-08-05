package desafios;

public class ContaBancariaInstance {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria();
        minhaConta.setNumeroDaConta(1902);
        minhaConta.setSaldo(3000);
        minhaConta.setTitular("Henrique");

        System.out.println("Numero da conta: " + minhaConta.getNumeroDaConta());
        System.out.println("Saldo: " + minhaConta.getSaldo());
        System.out.println("Titular: " + minhaConta.getTitular());

        minhaConta.setSaldo(1500);
        System.out.println("Novo Saldo: " + minhaConta.getSaldo());
    }
}
