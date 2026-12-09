package modulo02_condicionais;

import java.util.Scanner;

public class Ex01FacilAprovacao {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a primeira nota: ");
        double primeiraNota = scanner.nextDouble();

        System.out.print("Informe a segunda nota: ");
        double segundaNota = scanner.nextDouble();

        System.out.print("Informe o percentual de frequência (em %): ");
        int percentualFrequencia = scanner.nextInt();

        double media = (primeiraNota + segundaNota) / 2.0;

        if(media >= 7.0 && percentualFrequencia >= 75) {
            System.out.println("Aprovado!");
        } else if(media >= 5.0 && media < 7.0 && percentualFrequencia >= 75){
            System.out.println("Em recuperação");
        } else {
            System.out.println("Reprovado");
        }

        scanner.close();
    }
}