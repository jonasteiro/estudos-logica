package modulo03_lacos;

import java.util.Scanner;

public class Ex03DificilMenuCaixa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        double saldo = 500.00;

        do {
            System.out.println("----- ----- ----- ----- -----");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Sair");
            System.out.println("----- ----- ----- ----- -----");
            System.out.print("Informe uma opção de 1 a 4: ");
            opcao = scanner.nextInt();
        } while (opcao != 4);

        scanner.close();
    }
}