package modulo06_algoritmos;

import java.util.Arrays;
import java.util.Scanner;

public class Ex04FacilInverterArray {
    public static void inverterArray(int[] numeros){
        for(int i = 0; i < numeros.length; i++){
            int temp = numeros[i];
            numeros[i] = numeros[numeros.length - 1 - i];
            numeros[numeros.length - 1 - i]; = temp;

            if(i == numeros.length / 2){
                break;
            }

        }
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe uma quantidade: ");
        int quantidadeNumeros = scanner.nextInt();
        int[] numeros = new int[quantidadeNumeros];

        for(int i = 0; i < quantidadeNumeros; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();

            numeros[i] = numero;
        }

        System.out.println("Array antes da inversão: ");
        System.out.println(Arrays.toString(numeros));


        System.out.println("--- --- --- --- ---");
        inverterArray(numeros);
        System.out.println("Array depois da inversão: ");
        System.out.println(Arrays.toString(numeros));

        scanner.close();
    }
}