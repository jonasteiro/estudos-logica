package modulo03_lacos;

import java.util.Scanner;

public class Ex01FacilSomaPares {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe um número: ");
        int numero = scanner.nextInt();
        int contadorPares = 0;
        int somaPares = 0;
        boolean numeroValido;

        if(numero > 0){
            for(int indice = 1; indice <= numero; indice++){
                if(indice % 2 == 0){
                    somaPares += indice;
                    contadorPares++;
                }
            }
            numeroValido = true;
        } else {
            numeroValido = false;
            System.out.println("O número não é positivo");
        }

        if(numeroValido){
            System.out.println("A soma dos pares é " + somaPares);
            System.out.println("A quantidade de pares é " + contadorPares);
        }

        scanner.close();
    }
}