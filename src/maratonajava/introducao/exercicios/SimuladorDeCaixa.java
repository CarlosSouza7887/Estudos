package maratonajava.introducao.exercicios;

import java.util.Scanner;


public class SimuladorDeCaixa {
    public static void main(String[] args) {
        double valor, total = 0, desconto, vfinal;
        int itens = 0;
        Scanner sc = new Scanner(System.in);


        System.out.print("Digite o valor do produto (0 para encerrar): ");
        valor = sc.nextDouble();
        while (valor != 0) {
            total = valor + total;
            itens++;

            System.out.print("Digite o valor do produto (0 para encerrar): ");

            valor = sc.nextDouble();

        }
        System.out.println("Itens registrados: " + itens);
        if (total > 100) {
            desconto = total * 0.10;
            vfinal = total - desconto;
            System.out.println("Total bruto: R$ " + total);
            System.out.println("Desconto (10%) : R$ " + desconto);
            System.out.println("Valor final: R$ " + vfinal);
        } else {
            System.out.println("----------------------------------------");
            System.out.println("Valor final: R$ " + total);
            System.out.println("Sem desconto: ");

        }
        sc.close();
    }

}
