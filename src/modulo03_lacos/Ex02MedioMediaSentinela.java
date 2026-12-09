package modulo03_lacos;

import java.util.Scanner;

public class Ex02MedioMediaSentinela {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe uma nota: ");
        double nota = scanner.nextDouble();
        int contadorNotaValida = 0;
        double media = 0;
        double maiorNotaRegistrada = 0;
        boolean notaValida = false;

        while(nota != -1){
            if(nota < 0.0 || nota > 10.0){
                System.out.println("Nota inválida");
            } else {
                if(nota > maiorNotaRegistrada){
                    maiorNotaRegistrada = nota;
                }

                contadorNotaValida++;
                media += nota;

                notaValida = true;
            }

            System.out.print("Informe uma nota: ");
            nota = scanner.nextDouble();
        }


        System.out.println("Foram " + contadorNotaValida + " notas válidas");

        if(notaValida){
            media = media / contadorNotaValida;
            System.out.printf("A média foi de %.1f%n", media);
            System.out.printf("A maior nota registrada foi %.1f", maiorNotaRegistrada);
        }

        scanner.close();
    }
}