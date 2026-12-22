package modulo06_algoritmos;

import java.util.ArrayList;
import java.util.Scanner;

public class Ex03DificilOrdenacao {
    public static int ordenarCrescente(int[] numeros){
        int trocas = 0;

        for(int i = 0; i < numeros.length - 1; i++){
            for(int j = 0; j < numeros.length - 1 - i; j++){
                if(numeros[j] > numeros[j + 1]){
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                    trocas++;
                }
            }
        }

        return trocas;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe quantos números você deseja: ");
        int quantidadeNumeros = scanner.nextInt();
        int[] numeros = new int[quantidadeNumeros];

        for(int i = 0; i < quantidadeNumeros; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();
            numeros[i] = numero;
        }

        System.out.println("Array antes da ordenação: ");
        for(int i = 0; i< numeros.length; i++){
            System.out.println("Número " + (i + 1) + "º: " + numeros[i]);
        }

        System.out.println("--- --- ---");
        System.out.println("Foram feitas: " + ordenarCrescente(numeros) + " trocas");
        System.out.println("Array depois da ordenação: ");
        for(int i = 0; i< numeros.length; i++){
            System.out.println("Número " + (i + 1) + "º: " + numeros[i]);
        }
        scanner.close();
    }
}