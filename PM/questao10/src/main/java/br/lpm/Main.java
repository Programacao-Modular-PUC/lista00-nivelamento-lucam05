package br.lpm;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] vendas = new double[12][4];
        double totalVendas=0.0;
        double[] totalMes = new double[12];
        double[] totalSemana = new double[4];
        String[] mes = {
            "janeiro", "fevereiro", "março", "abril",
            "maio", "junho", "julho", "agosto",
            "setembro", "outubro", "novembro", "dezembro"
        };
        for(int i=0;i<12;i++){
            for(int j=0;j<4;j++){
                System.out.print("Digite o total vendido na semana"+(j+1)+"do mês "+mes[i]+":");
                vendas[i][j]=sc.nextDouble();
                totalMes[i]+=vendas[i][j];
                totalSemana[j] += vendas[i][j];
                totalVendas+=vendas[i][j];
            }
        }

        System.out.println("--- Relatório ---");
        for(int i=0;i<12;i++){
            System.out.println("O total vendido no mês de "+mes[i]+"foi de: R$"+totalMes[i]);
        }
        System.out.println();
        for (int j = 0; j < 4; j++) {
            System.out.println("Total vendido na semana " + (j + 1) + " no ano: R$ " + totalSemana[j]);
        }
        System.out.println("\nO total vendido na loja foi de: R$ "+totalVendas);
    
    sc.close();
    }
}