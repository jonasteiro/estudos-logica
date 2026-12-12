package modulo04_funcoes;

import java.util.Scanner;

public class Ex04FacilDesconto {
    public static double calcularPrecoFinal(double precoOriginal, double percentualDesconto){
        return precoOriginal - (precoOriginal * (percentualDesconto / 100.0));
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o preço: R$ ");
        double preco = scanner.nextDouble();

        System.out.print("Informe o percentual: ");
        int percentual = scanner.nextInt();

        if(preco > 0.0 && percentual >= 0 && percentual <= 100){
            System.out.printf("Preço com desconto: R$%.2f%n", calcularPrecoFinal(preco, percentual));
            System.out.printf("O valor economizado foi de: R$%.2f", (preco - calcularPrecoFinal(preco, percentual)));
        } else{
            System.out.println("O preço ou percentual são inválidos");
        }

        scanner.close();
    }
}