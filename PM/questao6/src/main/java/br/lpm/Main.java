package br.lpm;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int QUESTOES=8;
        int ALUNOS=10;
        double porcentagem_aprovada;
        int aprovados=0;
        int nota;

        char[] gabarito = new char[QUESTOES];
        char[] resposta = new char[QUESTOES];

        System.out.println("Digite o gabarito da prova (8 letras):");
        for(int i=0;i<QUESTOES;i++){
            System.out.print("Questão " + (i + 1) + ": ");
            gabarito[i] = scanner.next().charAt(0);
        }

        System.out.println("\n--- Correção das provas ---");
        System.out.println("\n--- As provas vão ser corrigidas em ordem crescente ---");
        for(int i=0;i<ALUNOS;i++){
            System.out.println("Digite as respostas do aluno:");
            for (int j = 0; j < QUESTOES; j++) {
                System.out.print("Questão " + (j + 1) + ": ");
                resposta[j] = scanner.next().charAt(0);
            }
            nota = 0;
            for(int j=0;j<QUESTOES;j++){
                if(resposta[j]==gabarito[j]){
                    nota++;
                }
            }
            System.out.println("Aluno nº " + (i+1) + " - Nota: " + nota);
            if(nota>=6){
                aprovados++;
            }
        }
        porcentagem_aprovada=(aprovados*100.0)/ALUNOS;

        System.out.println("\nPorcentagem de aprovação: " + porcentagem_aprovada + "%");


        scanner.close();
    }
}