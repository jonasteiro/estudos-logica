package modulo06_algoritmos_parte2;

import java.util.Arrays;
import java.util.Scanner;

public class Ex02MedioMesclarOrdenados {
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

    public static int[] mesclarOrdenados(int[] a, int[] b){
        selectionSort(a);
        selectionSort(b);
        int[] arrayMesclado = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while(i < a.length && j < b.length){
            if(a[i] < b[j]){
                arrayMesclado[k] = a[i];
                i++;
            } else{
                arrayMesclado[k] = b[j];
                j++;
            }

            k++;
        }

        while(i < a.length){
            arrayMesclado[k] = a[i];
            i++;
            k++;
        }

        while(j < b.length){
            arrayMesclado[k] = b[j];
            j++;
            k++;
        }

        return arrayMesclado;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a quantidade do 1º array: ");
        int primeiraQuantidade = scanner.nextInt();
        int[] primeiroArray = new int[primeiraQuantidade];

        for(int i = 0; i < primeiroArray.length; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();
            primeiroArray[i] = numero;
        }

        System.out.println("----- ----- ----- ----- ----- ----- ----- -----");

        System.out.print("Informe a quantidade do 2º array: ");
        int segundaQuantidade = scanner.nextInt();
        int[] segundoArray = new int[segundaQuantidade];

        for(int i = 0; i < segundoArray.length; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();
            segundoArray[i] = numero;
        }

        System.out.println("Array mesclado: " + Arrays.toString(mesclarOrdenados(primeiroArray, segundoArray)));
        scanner.close();
    }
}