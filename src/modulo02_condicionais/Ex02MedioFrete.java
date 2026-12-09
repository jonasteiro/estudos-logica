package modulo02_condicionais;

import java.util.Scanner;

public class Ex02MedioFrete {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o valor da compra: ");
        double valorCompra = scanner.nextDouble();

        System.out.print("Informe o código da região: ");
        int codigo = scanner.nextInt();

        double frete = 0;
        double precoTotal = 0;

        if(codigo >= 1 && codigo <= 5){
            if (valorCompra >= 200.0) {
                System.out.println("O frete é grátis.");
            } else if (valorCompra > 0) {
                switch (codigo) {
                    case 1:
                        frete = 15.0;
                        break;
                    case 2:
                        frete = 20.0;
                        break;
                    case 3:
                        frete = 25.0;
                        break;
                    case 4:
                        frete = 30.0;
                        break;
                    case 5:
                        frete = 35.0;
                        break;
                    default:
                        System.out.println("Código inexistente ou inválido.");
                        break;
                }
            } else {
                System.out.println("O produto é grátis.");
            }

            precoTotal = valorCompra + frete;
            System.out.printf("O valor do produto é R$ %.2f%n", valorCompra);
            System.out.printf("O frete neste caso é R$ %.2f%n", frete);
            System.out.printf("O valor total foi de R$ %.2f", precoTotal);
        } else {
            System.out.println("O código é inválido");
        }

        scanner.close();
    }
}