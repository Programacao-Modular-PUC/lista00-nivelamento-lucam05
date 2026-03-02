package br.lpm;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o tamanho do vetor X (n): ");
        int n = scanner.nextInt();
        int[] X = new int[n];

        System.out.print("Digite o tamanho do vetor Y (m): ");
        int m = scanner.nextInt();
        int[] Y = new int[m];
        int[] Z = new int[m+n];
        int tamanhoZ = 0;

        System.out.println("Digite os elementos do vetor X:");
        for (int i = 0; i < n; i++) {
            X[i] = scanner.nextInt();
        }
        System.out.println("Digite os elementos do vetor Y:");
        for (int i = 0; i < m; i++) {
            Y[i] = scanner.nextInt();
        }


        for (int i = 0; i < n; i++) {
            boolean repetido = false;
            for (int j = 0; j < tamanhoZ; j++) {
                if (Z[j] == X[i]) {
                    repetido = true;
                    break;}
                }
               if (!repetido) {
                Z[tamanhoZ] = X[i];
                tamanhoZ++;
            }
        }
        for (int i = 0; i < m; i++) {
            boolean repetido = false;
            for (int j = 0; j < tamanhoZ; j++) {
                if (Z[j] == Y[i]) {
                    repetido = true;
                    break;
                }
            }
            if (!repetido) {
                Z[tamanhoZ] = Y[i];
                tamanhoZ++;
            }
        }
        System.out.println("\nVetor União Z:");
        for (int i = 0; i < (m+n); i++) {
            System.out.print(Z[i] + " ");
        }
        System.out.println();



        scanner.close();
    }
}