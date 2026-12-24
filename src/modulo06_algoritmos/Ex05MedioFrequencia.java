package modulo06_algoritmos;

import java.util.Scanner;

public class Ex05MedioFrequencia {
    public static int elementoMaisFrequente(int[] numeros){
        int numeroMaisEncontrado = -1;
        int maiorQuantidadeEncontrada = 0;

        for(int i = 0; i < numeros.length; i++){
            int contador = 0;
            for(int j = 0; j < numeros.length; j++){
                if(numeros[i] == numeros[j]){
                    contador++;
                }
            }

            if(contador > maiorQuantidadeEncontrada){
                numeroMaisEncontrado = numeros[i];
                maiorQuantidadeEncontrada = contador;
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

        int campeao = elementoMaisFrequente(numeros);
        int contador = 0;
        for(int i = 0; i < numeros.length; i++){
            if(numeros[i] == campeao){
                contador++;
            }
        }

        System.out.println("----- ----- ----- ----- -----");
        System.out.println("O número mais frequente é: " + campeao);
        System.out.println(campeao + " teve " + contador + " ocorrências");
        scanner.close();
    }
}