package Desafio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ControleDeCompras {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Cartao cartao = new Cartao();
        ArrayList<Compra> listaDeCompras = new ArrayList<>();

        System.out.println("Digite o limite do cartão: ");
        cartao.setLimite(leitura.nextInt());

        int opcao = 1;
        while(opcao == 1){
            leitura.nextLine();
            System.out.println("Digite a descrição da compra: ");
            String produto = leitura.next();
            System.out.println("Digite o valor do produto: ");
            double valor = leitura.nextDouble();

            Compra compra = new Compra();
            compra.setProduto(produto);
            compra.setValor(valor);
            if (cartao.comprar(valor)){
                listaDeCompras.add(compra);
                System.out.println("Compra realizada!");

            }else {

                System.out.printf("""
                ******************************
                COMPRAS REALIZADAS:
                
                %s
                
                *******************************
                
                Saldo do cartão: R$ %.2f
                """,listaDeCompras,cartao.getLimite());
            }

            System.out.println("Digite 0 para sair ou 1 para continuar: ");
            opcao = leitura.nextInt();

            Collections.sort(listaDeCompras);
            String listaFormatada = listaDeCompras.stream().map(Compra::toString).collect(Collectors.joining("\n"));

            if (opcao == 0){
                System.out.printf("""
                ******************************
                COMPRAS REALIZADAS:
                
                %s
                
                *******************************
                
                Saldo do cartão: R$ %.2f
                """, listaFormatada,cartao.getLimite());
            }
        }
    }
}
