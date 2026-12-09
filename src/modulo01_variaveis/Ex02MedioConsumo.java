package modulo01_variaveis;

import java.util.Scanner;

public class Ex02MedioConsumo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a distância percorrida: ");
        int distancia = scanner.nextInt();

        System.out.print("Informe a quantidade de combustível: ");
        int qtdCombustivel = scanner.nextInt();

        System.out.print("Informe o preço do litro da gasolina: ");
        double precoLitro = scanner.nextDouble();

        double consumoMedio = (double) distancia / (double) qtdCombustivel;
        double custoViagem = precoLitro * (double) qtdCombustivel;

        System.out.printf("O consumo foi de %.1f km/L%n", consumoMedio);
        System.out.printf("O custo da viagem foi de R$ %.2f", custoViagem);

        scanner.close();
    }
}