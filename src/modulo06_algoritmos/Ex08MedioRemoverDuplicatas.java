package modulo06_algoritmos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Ex08MedioRemoverDuplicatas {
    public static ArrayList<Integer> removerDuplicatas(int[] numeros){
        ArrayList<Integer> numerosSemDuplicatas = new ArrayList<>();

        for(int i = 0; i < numeros.length; i++){
            boolean ehNumeroRepetido = false;
            for(int j = 0; j < numerosSemDuplicatas.size(); j++){
                if(numeros[i] == numerosSemDuplicatas.get(j)){
                    ehNumeroRepetido = true;
                    break;
                }
            }

            if(!ehNumeroRepetido){
                numerosSemDuplicatas.add(numeros[i]);
            }
        }

        return numerosSemDuplicatas;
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

        System.out.println("Array antes: " + Arrays.toString(numeros));
        System.out.println("Array depois: " + removerDuplicatas(numeros));
        scanner.close();
    }
}