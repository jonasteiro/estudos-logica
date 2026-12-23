package modulo06_algoritmos;

import java.util.Scanner;

public class Ex05MedioFrequencia {
    public static int elementoMaisFrequente(int[] numeros){
        int numeroMaisEncontrado = -1;

        for(int i = 0; i < numeros.length - 1; i++){
            for(int j = 0; j < numeros.length - 1 - i; j++){

            }
        }

        return numeroMaisEncontrado;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe uma quantidade: ");
        int quantidade = scanner.nextInt();
        int[] numeros = new int[quantidade];

        for(int i = 0; i < quantidade; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();
            numeros[i] = numero;
        }

        System.out.println(elementoMaisFrequente(numeros));
        scanner.close();
    }
}