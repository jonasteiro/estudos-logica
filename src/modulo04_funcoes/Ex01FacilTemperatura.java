package modulo04_funcoes;

import java.util.Scanner;

public class Ex01FacilTemperatura {
    public static double celsiusParaFahrenheit(double celsius){
        double tempFahrenheit;

        tempFahrenheit = ((9.0 * celsius) + 160) / 5;
        return tempFahrenheit;
    }

    public static double fahrenheitParaCelsius(double fahrenheit){
        double tempCelsius;

        tempCelsius = (5 * (fahrenheit - 32)) / 9;
        return tempCelsius;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe um valor para a temperatura: ");
        double temperatura = scanner.nextDouble();

        System.out.print("Informe o tipo da conversão (1 ou 2): ");
        int opcao = scanner.nextInt();

        if(opcao == 1){
            System.out.printf("A temperatura em °F: %.1f", celsiusParaFahrenheit(temperatura));
        } else if(opcao == 2){
            System.out.printf("A temperatura em °C: %.1f", fahrenheitParaCelsius(temperatura));
        } else {
            System.out.println("Opção inválida");
        }

        scanner.close();
    }
}