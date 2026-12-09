package modulo01_variaveis;

import java.util.Scanner;

public class Ex01FacilCompra {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o nome do produto: ");
        String nome = scanner.nextLine();

        System.out.print("Informe o preço unitário em R$: ");
        double precoUnitario = scanner.nextDouble();

        System.out.print("Informe a quantidade desejada: ");
        int quantidade = scanner.nextInt();

        double valorTotal = precoUnitario * quantidade;
        System.out.printf("Produto: %s | Qtd: %d | Total: R$ %.2f", nome, quantidade, valorTotal);

        scanner.close();
    }
}