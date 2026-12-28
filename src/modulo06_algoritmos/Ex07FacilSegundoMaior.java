package modulo06_algoritmos;

import java.util.Scanner;

public class Ex07FacilSegundoMaior {
    public static int encontrarMaior(int[] numeros){
        int maiorNumero = Integer.MIN_VALUE;
        for(int i = 0; i < numeros.length; i++){
            if(numeros[i] > maiorNumero){
                maiorNumero = numeros[i];
            }
        }

        return maiorNumero;
    }

    public static int encontrarSegundoMaior(int[] numeros){
        int maiorNumero = encontrarMaior(numeros);
        int segundoMaiorNumero = Integer.MIN_VALUE;

        for(int i = 0; i < numeros.length; i++){
            if(numeros[i] != maiorNumero && numeros[i] > segundoMaiorNumero){
                segundoMaiorNumero = numeros[i];
            }
        }

        return segundoMaiorNumero;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe uma quantidade: ");
        int quantidade = scanner.nextInt();
        System.out.println("-----  -----  -----  -----");

        int[] numeros = new int[quantidade];
        for(int i = 0; i < quantidade; i++){
            System.out.print("Informe o " + (i + 1) + "º número: ");
            int numero = scanner.nextInt();
            numeros[i] = numero;
        }

        System.out.println("-----  -----  -----  -----");
        System.out.println("O segundo maior número é: " + encontrarSegundoMaior(numeros));
        scanner.close();
    }
}