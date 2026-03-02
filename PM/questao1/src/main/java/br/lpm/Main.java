package br.lpm;

import java.util.Scanner;

public class Main {
    public static int fatorial(int x){
        if(x==0 || x==1){
            return 1;
        }
        
        return x*fatorial(x-1);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x, resultado;
        System.out.print("Digite um numero para calcular seu fatorial: ");
        x = scanner.nextInt();
        resultado = fatorial(x);
        System.out.println("Resultado do fatorial = "+resultado);

       

        scanner.close();
    }
}