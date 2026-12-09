package modulo01_variaveis;

import java.util.Scanner;

public class Ex03DificilCedulas {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe um valor inteiro: R$ ");
        int valor = scanner.nextInt();

        int resto;

        int divisaoPorCem = valor / 100;
        resto = valor % 100;

        int divisaoPorCinquenta = resto / 50;
        resto = resto % 50;

        int divisaoPorVinte = resto / 20;
        resto = resto % 20;

        int divisaoPorDez = resto / 10;
        resto = resto % 10;

        int divisaoPorCinco = resto / 5;
        resto = resto % 5;

        int divisaoPorDois = resto / 2;
        resto = resto % 2;

        int divisaoPorUm = resto;

        System.out.println(divisaoPorCem + " cédulas de R$100");
        System.out.println(divisaoPorCinquenta + " cédulas de R$50");
        System.out.println(divisaoPorVinte + " cédulas de R$20");
        System.out.println(divisaoPorDez + " cédulas de R$10");
        System.out.println(divisaoPorCinco + " cédulas de R$5");
        System.out.println(divisaoPorDois + " cédulas de R$2");
        System.out.println(divisaoPorUm + " moedas de R$1");
        scanner.close();
    }
}