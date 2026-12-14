package modulo04_funcoes;

import java.util.Scanner;

public class Ex05MedioContarVogais {
    public static boolean ehVogal(char letra){
        if(letra == 'A' || letra == 'a' || letra == 'E' || letra == 'e' || letra == 'I' || letra == 'i' || letra == 'O' || letra == 'o' || letra == 'U' || letra == 'u'){
            return true;
        }
        return false;
    }

    public static int contarVogais(String texto){
        int contador = 0;
        for(int i = 0; i < texto.length(); i++){
            char letra = texto.charAt(i);

            if(ehVogal(letra)){
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe uma frase: ");
        String frase = scanner.nextLine();

        System.out.println(contarVogais(frase) + " vogais");
        scanner.close();
    }
}