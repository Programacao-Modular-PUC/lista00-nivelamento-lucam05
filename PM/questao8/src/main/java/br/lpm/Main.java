package br.lpm;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int Objetos =10;
        double[] valorUnitario= new double[Objetos];
        int[] quantidadeVendia = new int[Objetos];
        double vendaTotal=0.0;
        double[] valorTotalObjeto= new double[Objetos];
        
        int contador=0;
        double comissao;

        for(int i=0;i<Objetos;i++){
            System.out.print("Digite o preço do objeto"+(i+1)+": ");
            valorUnitario[i]=scanner.nextDouble();
            System.out.print("Digite a quantidade vendida do objeto"+(i+1)+": ");
            quantidadeVendia[i]=scanner.nextInt();

            vendaTotal+=quantidadeVendia[i]*valorUnitario[i];
            valorTotalObjeto[i]=quantidadeVendia[i]*valorUnitario[i];
        }
        comissao = vendaTotal*0.05;
        int objetoMaisVendido=quantidadeVendia[0];
         System.out.println("\n--- RELATÓRIO DE VENDAS ---");
         for (int i = 0; i < Objetos; i++) {

            System.out.println("Objeto " + (i + 1) +
                    " | Quantidade: " + quantidadeVendia[i] +
                    " | Preço unitário: R$ " + valorUnitario[i] +
                    " | Total: R$ " + valorTotalObjeto[i]);
                if(quantidadeVendia[i]>objetoMaisVendido){
                objetoMaisVendido=quantidadeVendia[i];
                contador=i;
            }                
        }

        System.out.println("\nValor total das vendas: R$ " + vendaTotal);
        System.out.println("Comissão do vendedor (5%): R$ " + comissao);

        System.out.println("\nObjeto mais vendido:");
        System.out.println("Posição no vetor: " + contador);
        System.out.println("Quantidade vendida: " + objetoMaisVendido);
        System.out.println("Valor unitário: R$ " + valorUnitario[contador]);

        
        scanner.close();
    }
}