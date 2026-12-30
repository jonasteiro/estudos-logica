package modulo06_algoritmos;

import java.util.Arrays;
import java.util.Scanner;

public class Ex09DificilSelectionSort {
    public static void selectionSort(int[] numeros){
        for(int i = 0; i < numeros.length - 1; i++){
            int menorNumeroEncontrado = Integer.MAX_VALUE;
            int indice = -1;

            for(int j = i; j < numeros.length; j++){
                if(numeros[j] < menorNumeroEncontrado){
                    menorNumeroEncontrado = numeros[j];
                    indice = j;
                }
            }

            int variavelTemp = numeros[i];
            numeros[i] = menorNumeroEncontrado;
            numeros[indice] = variavelTemp;
        }
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a quantidade desejada: ");
        int quantidade = scanner.nextInt();
        int[] arrayDeNumeros = new int[quantidade];

        for(int i = 0; i < arrayDeNumeros.length; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();
            arrayDeNumeros[i] = numero;
        }

        System.out.println("Array antes da ordenação: " + Arrays.toString(arrayDeNumeros));
        selectionSort(arrayDeNumeros);
        System.out.println("Array depois da ordenação: " + Arrays.toString(arrayDeNumeros));

        scanner.close();
    }
}