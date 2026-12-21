package modulo06_algoritmos;

import java.util.Scanner;

public class Ex02MedioPalindromo {
    public static boolean ehPalindromo(String texto){
        texto = texto.toLowerCase().replace(" ", "");
        int primeiroIndice = 0;
        int ultimoIndice = texto.length() - 1;
        boolean ehPalidromo = false;

        for(int i = primeiroIndice; i < ultimoIndice; i++){
            char letraInicio = texto.charAt(i);
            char letraFim = texto.charAt(ultimoIndice);

            if(letraInicio == letraFim){
                ultimoIndice -= 1;
                ehPalidromo = true;
            } else {
                ehPalidromo = false;
                break;
            }
        }

        return ehPalidromo;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe uma palavra/frase: ");
        String frase = scanner.nextLine();

        System.out.println(ehPalindromo(frase));

        scanner.close();
    }
}