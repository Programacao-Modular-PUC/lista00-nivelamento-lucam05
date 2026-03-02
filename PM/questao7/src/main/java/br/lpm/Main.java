package br.lpm;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        int mesquente=0;
        int mesfrio=0;

        double[] mediaTemperatura = new double[12];
        String[] meses={
            "janeiro", "fevereiro", "março", "abril",
            "maio", "junho", "julho", "agosto",
            "setembro", "outubro", "novembro", "dezembro"
        };

        System.out.println("Digite a temperatura média de cada mês:");

        for (int i = 0; i < 12; i++) {
            System.out.print(meses[i] + ": ");
            mediaTemperatura[i] = scanner.nextDouble();
        }
        double maiorTemperatura = mediaTemperatura[0];
        double menorTemperatura = mediaTemperatura[0];
        for(int i=0;i<12;i++){
            if(maiorTemperatura<mediaTemperatura[i]){
                maiorTemperatura=mediaTemperatura[i];
                mesquente=i;
            }
            if(menorTemperatura>mediaTemperatura[i]){
                menorTemperatura=mediaTemperatura[i];
                mesfrio=i;
            }
        }
        System.out.println("\nMaior temperatura: " + maiorTemperatura + "°C em " + meses[mesquente]);
        System.out.println("Menor temperatura: " + menorTemperatura + "°C em " + meses[mesfrio]);


        scanner.close();
    }
}