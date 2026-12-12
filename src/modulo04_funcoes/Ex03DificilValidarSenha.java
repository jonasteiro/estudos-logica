package modulo04_funcoes;

import java.util.Scanner;

public class Ex03DificilValidarSenha {
    public static boolean temTamanhoMinimo(String senha){
        if(senha.length() < 8){
            return false;
        }

        return true;
    }

    public static boolean temMaiuscula(String senha){
        for(int i = 0; i < senha.length(); i++){
            Character letra = senha.charAt(i);

            if(Character.isUpperCase(letra)){
                return true;
            }
        }

        return false;
    }

    public static boolean temNumero(String senha){
        for(int i = 0; i < senha.length(); i++){
            Character letra = senha.charAt(i);

            if(Character.isDigit(letra)){
                return true;
            }
        }

        return false;
    }

    public static boolean naoTemEspaco(String senha){
        for(int i = 0; i < senha.length(); i++){
            Character letra = senha.charAt(i);

            if(Character.isWhitespace(letra)){
                return false;
            }
        }

        return true;
    }

    public static boolean senhaValida(String senha){
        if(!temTamanhoMinimo(senha)){
            System.out.println("A senha não tem ao mínimo 8 caracteres");
        }

        if(!temMaiuscula(senha)){
            System.out.println("A senha não tem caracteres maiúsculos");
        }

        if(!temNumero(senha)){
            System.out.println("A senha não possui números");
        }

        if(!naoTemEspaco(senha)){
            System.out.println("A senha tem espaços");
        }

        if(!temTamanhoMinimo(senha) || !temMaiuscula(senha) || !temNumero(senha) || !naoTemEspaco(senha)){
            return false;
        }

        return true;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Insira uma senha: ");
        String senha = scanner.nextLine();

        System.out.println("A senha é: " + senhaValida(senha));
        scanner.close();
    }
}