package modulo04_funcoes;

import java.util.Scanner;

public class Ex06DificilNumeroPerfeito {
    public static int somarDivisoresProprios(int numero){
        int soma = 0;

        for(int i = 1; i < numero; i++){
            if(numero % i == 0){
                soma += i;
            }
        }

        return soma;
    }

    public static boolean ehPerfeito(int numero){
        if(numero > 1 && somarDivisoresProprios(numero) == numero){
            return true;
        }

        return false;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe um número limite: ");
        int numeroLimite = scanner.nextInt();

        for(int i = 1; i <= numeroLimite; i++){
            if(ehPerfeito(i)){
                System.out.println(i + " é um número perfeito");
            }
        }

        scanner.close();
    }
}