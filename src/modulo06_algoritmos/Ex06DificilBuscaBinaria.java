package modulo06_algoritmos;

import java.util.Scanner;

public class Ex06DificilBuscaBinaria {
    public static int buscaBinaria(int[] numerosOrdenados, int alvo){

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
            // Só para contar na sequência diária
        }

        scanner.close();
    }
}