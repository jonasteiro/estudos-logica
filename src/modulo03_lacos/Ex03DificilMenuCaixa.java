package modulo03_lacos;

import java.util.Scanner;

public class Ex03DificilMenuCaixa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        double saldo = 500.00;
        int contadorDeposito = 0;
        int contadorSaque = 0;

        do {
            System.out.println("----- ----- ----- ----- -----");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Sair");
            System.out.println("----- ----- ----- ----- -----");
            System.out.print("Informe uma opção de 1 a 4: ");
            opcao = scanner.nextInt();

            if(opcao == 1){
                System.out.printf("Saldo consultado: R$ %.2f%n", saldo);
            } else if(opcao == 2){
                System.out.print("Informe o valor que deseja depositar: R$ ");
                double valorDepositar = scanner.nextDouble();

                if(valorDepositar <= 0){
                    System.out.println("Operação inválida");
                } else {
                    saldo = saldo + valorDepositar;
                    contadorDeposito++;
                    System.out.println("Depósito realizado");
                }
            } else if(opcao == 3){
                System.out.print("Informe o valor que deseja sacar: R$");
                double valorSacar = scanner.nextDouble();

                if(valorSacar <= 0 || valorSacar > saldo){
                    System.out.println("Operação inválida");
                } else {
                    saldo = saldo - valorSacar;
                    contadorSaque++;
                    System.out.println("Saque realizado");
                }
            } else if(opcao != 4){
                System.out.println("Opção inválida");
            }
        } while (opcao != 4);

        System.out.println("Foram feitos " + contadorDeposito + " operações de depósito válidas");
        System.out.println("Foram feitos " + contadorSaque + " operações de saque válidas");
        System.out.println("Foram feitos " + (contadorSaque + contadorDeposito) + " operações válidas");
        System.out.printf("O saldo atualizado é R$%.2f", saldo);
        scanner.close();
    }
}