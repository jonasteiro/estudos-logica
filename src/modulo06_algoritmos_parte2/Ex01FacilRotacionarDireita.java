package modulo06_algoritmos_parte2;

import java.util.Arrays;
import java.util.Scanner;

public class Ex01FacilRotacionarDireita {
    public static void rotacionarDireita(int[] numeros){
        for(int i = 0; i < ){

        }
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe uma quantidade: ");
        int quantidade = scanner.nextInt();
        int[] numeros = new int[quantidade];

        for(int i = 0; i < numeros.length; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();
            numeros[i] = numero;
        }

        System.out.println("Array antes da rotação: " + Arrays.toString(numeros));
        rotacionarDireita(numeros);
        System.out.println("Array depois da rotação: " + Arrays.toString(numeros));

        scanner.close();
    }
}