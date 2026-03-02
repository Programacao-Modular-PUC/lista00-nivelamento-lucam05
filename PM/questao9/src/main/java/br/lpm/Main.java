package br.lpm;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int[] pares = new int[6];
        int[] impares = new int[6];
        int[] posPares = new int[6];
        int[] posImpares = new int[6];
        int somaPares=0;
        int contadorPares=0;
        int contadorImpares=0;
        for(int i=0;i<6;i++){
            System.out.print("Digite o" +(i+1)+"º numero: ");
            numero = sc.nextInt();
            if(numero%2==0){
                somaPares+=numero;
                pares[contadorPares]=numero;
                posPares[contadorPares] = i + 1;;
                contadorPares++;
            }
            else{
                impares[contadorImpares]=numero;
                posImpares[contadorImpares] = i + 1;
                contadorImpares++;
            }
        }
        System.out.println("\nRELATÓRIO");
        System.out.println("Os números pares são:");
        for(int i=0;i<contadorPares;i++){
           System.out.println("número " + pares[i] + " na posição " + posPares[i]);
        }
        System.out.println("Soma dos pares = "+somaPares);

        System.out.println("Os números ímpares são:");
        for(int i=0;i<contadorImpares;i++){
            System.out.println("número " + impares[i] + " na posição " + posImpares[i]);
        }
        System.out.println("Quantidade de numeros impares ="+contadorImpares);




        sc.close();
    }
}