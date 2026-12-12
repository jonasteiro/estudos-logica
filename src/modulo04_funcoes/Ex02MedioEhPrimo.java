package modulo04_funcoes;

import java.util.Scanner;

public class Ex02MedioEhPrimo {
    public static boolean ehPrimo(int numero){
        if(numero <= 1){
            return false;
        }

        for(int i = 2; i < numero; i++){
            if(numero % i == 0){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o número de início: ");
        int numInicio = scanner.nextInt();

        System.out.print("Informe o número de fim: ");
        int numFim = scanner.nextInt();

        int contadorPrimo = 0;
        for(int i = numInicio; i <= numFim; i++){
            if(ehPrimo(i)){
                System.out.println(i + " é primo");
                System.out.println("----- ----- -----");
                contadorPrimo++;
            }
        }

        System.out.println("Foram encontrados " + contadorPrimo + " números primos");
        scanner.close();
    }
}