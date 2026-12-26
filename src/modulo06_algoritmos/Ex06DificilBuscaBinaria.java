package modulo06_algoritmos;

import java.util.Scanner;

public class Ex06DificilBuscaBinaria {
    public static int buscaBinaria(int[] numerosOrdenados, int alvo){
        int inicio = 0;
        int fim = numerosOrdenados.length - 1;

        while(inicio <= fim){
            int meio = (inicio + fim) / 2;

            if(alvo == numerosOrdenados[meio]){
                return meio;
            } else if(alvo > numerosOrdenados[meio]){
                inicio = meio + 1;
            } else{
                fim = meio - 1;
            }
        }

        return -1;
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

        System.out.println("Índice do número 50: " + buscaBinaria(numeros, 50));
        System.out.println("Índice do número 10: " + buscaBinaria(numeros, 10));
        System.out.println("Índice do número 70: " + buscaBinaria(numeros, 70));
        System.out.println("Índice do número 55: " + buscaBinaria(numeros, 55));
        scanner.close();
    }
}