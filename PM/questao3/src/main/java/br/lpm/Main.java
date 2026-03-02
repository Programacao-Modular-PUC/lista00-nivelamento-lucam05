package br.lpm;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.print("Digite quantos alunos vai matricular:");
        n = scanner.nextInt();

        int[] programacao = new int[n];
        int[] modelagem = new int[n];
         System.out.print("Digite as matrículas dos alunos de Programação :");
        for(int i=0;i<n;i++){
            System.out.print("Aluno " + (i + 1) + ": ");
            programacao[i]=scanner.nextInt();

        }
        System.out.print("Digite as matrículas dos alunos de Modelagem :");
        for(int i=0;i<n;i++){
            System.out.print("Aluno " + (i + 1) + ": ");
            modelagem[i]=scanner.nextInt();
        }
        System.out.println("--- Os Alunos matriculados em ambas são: ");
        boolean encontrouIntersecao = false;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(programacao[i]==modelagem[i]){
                System.out.println("Matrícula: " + programacao[i]);
                encontrouIntersecao=true;
                break;
            }
            }
        }
        if(!encontrouIntersecao){
            System.out.println("Nenhum aluno está matriculado simultaneamente nas duas UCs.");
        }

        scanner.close();
    }
}