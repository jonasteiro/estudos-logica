package modulo06_algoritmos;

import java.util.Scanner;

public class Ex01FacilBuscaLinear {
    public static int buscarElemento(int[] numeros, int alvo){
        for(int i = 0; i < numeros.length; i++){
            if(numeros[i] == alvo){
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[6];

        for(int i = 0; i < numeros.length; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();

            numeros[i] = numero;
        }

        System.out.println("----- ----- ----- ----- -----");
        System.out.print("Informe um valor para buscar: ");
        int numeroBusca = scanner.nextInt();

        System.out.println("----- ----- ----- ----- -----");
        System.out.println("Índice: " + buscarElemento(numeros, numeroBusca));

        scanner.close();
    }
}