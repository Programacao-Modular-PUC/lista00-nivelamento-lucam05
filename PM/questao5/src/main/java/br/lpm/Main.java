package br.lpm;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int idade;
        int maiorIdade = Integer.MIN_VALUE;
        int menorIdade = Integer.MAX_VALUE;
        int contador=0;


        String sexo, olhos, cabelos;

        while(true){
            System.out.print("Digite a idade (-1 para encerrar): ");
            idade = scanner.nextInt();

            if (idade == -1) {
                break;
            }
            System.out.print("Digite o sexo (M/F): ");
            sexo = scanner.next();

            System.out.print("Digite a cor dos olhos (azuis, verdes, castanhos): ");
            olhos = scanner.next();

            System.out.print("Digite a cor dos cabelos (louros, castanhos, pretos): ");
            cabelos = scanner.next();

            if(idade>maiorIdade){
                maiorIdade=idade;
            }
            if(idade<menorIdade){
                menorIdade=idade;
            }
            if(sexo.equalsIgnoreCase("F")&& idade>=18 && idade<=35 && olhos.equalsIgnoreCase("verdes")&& cabelos.equalsIgnoreCase("louros")){
                contador++;
            }
        }
        if (maiorIdade == Integer.MIN_VALUE) {
            System.out.println("Nenhum habitante foi informado.");
        }else{
            System.out.println("\nRESULTADOS:");
            System.out.println("Maior idade: " + maiorIdade);
            System.out.println("Menor idade: " + menorIdade);
            System.out.println("Quantidade de mulheres entre 18 e 35 anos com olhos verdes e cabelos louros: " + contador);
        }

        scanner.close();
    }
}