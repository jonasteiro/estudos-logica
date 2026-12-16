package modulo05_arrays_listas;

import java.util.Scanner;

public class Ex01FacilTemperaturasArray {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double[] temperaturas = new double[7];

        for(int i = 0; i < temperaturas.length; i++){
            System.out.print("Informe a " + (i + 1) + "º temperatura: ");
            double temperatura = scanner.nextDouble();

            temperaturas[i] = temperatura;
        }

        double somaDasTemps = 0;
        for(int i = 0; i < temperaturas.length; i++){
            somaDasTemps += temperaturas[i];
        }
        double mediaSemanal = somaDasTemps / temperaturas.length;

        double maiorTemperatura = temperaturas[0];
        for(int i = 1; i < temperaturas.length; i++){
            if(temperaturas[i] > maiorTemperatura){
                maiorTemperatura = temperaturas[i];
            }
        }

        double menorTemperatura = temperaturas[0];
        for(int i = 1; i < temperaturas.length; i++){
            if(temperaturas[i] < menorTemperatura){
                menorTemperatura = temperaturas[i];
            }
        }

        System.out.printf("A média semanal é %.1f%n", mediaSemanal);
        System.out.printf("A maior temperatura foi %.1f%n", maiorTemperatura);
        System.out.printf("A menor temperatura foi %.1f%n", menorTemperatura);

        int contador = 0;
        for(int i = 0; i < temperaturas.length; i++){
            if(temperaturas[i] > mediaSemanal){
                contador++;
                System.out.printf("%.1f é maior que a média semanal de %.1f%n", temperaturas[i], mediaSemanal);
            }
        }

        System.out.println("----- ----- ----- ----- ----------");
        System.out.println("Então, no total, " + contador + " dias acima da média");
        scanner.close();
    }
}