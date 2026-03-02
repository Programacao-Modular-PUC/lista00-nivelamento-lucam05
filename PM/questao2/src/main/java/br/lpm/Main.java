package br.lpm;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int x,y,z;
        System.out.print("Digite numero inteiro de x: ");
        x= scanner.nextInt();
        System.out.print("Digite numero inteiro de y: ");
        y= scanner.nextInt();
        System.out.print("Digite numero inteiro de z: ");
        z= scanner.nextInt();
        int[] vector = new int[3];

        vector[0]=x;
        vector[1]=y;
        vector[2]=z;
        
        int maior=vector[0];
        int menor=vector[0];
        for(int j=0;j<3;j++){
            if(maior<vector[j]){
                maior=vector[j];
            }
            if(menor>vector[j]){
                menor=vector[j];
            }
        }
        if(x>y && x<z){
            System.out.println("O número x está dentro do intervalo [y, z]");
        }
        else{
            System.out.println("O número x não está dentro do intervalo [y, z]");
        }
        if(x%y==0 && x%z==0){
            System.out.println("O número x é divisível por y e z");
        }
        else{
            System.out.println("O número x não é divisível por y e z");
        }
        System.out.println("O maior número é: "+maior);
        System.out.println("O menor número é: "+menor);
        

        scanner.close();
    }
}