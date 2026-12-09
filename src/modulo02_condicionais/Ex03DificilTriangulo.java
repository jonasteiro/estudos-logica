package modulo02_condicionais;

import java.util.Scanner;

public class Ex03DificilTriangulo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o valor do primeiro lado: ");
        double primeiroLado = scanner.nextDouble();

        System.out.print("Informe o valor do segundo lado: ");
        double segundoLado = scanner.nextDouble();

        System.out.print("Informe o valor do terceiro lado: ");
        double terceiroLado = scanner.nextDouble();

        if(primeiroLado > 0.0 && segundoLado > 0.0 && terceiroLado > 0.0
        && primeiroLado + segundoLado > terceiroLado && segundoLado + terceiroLado > primeiroLado
                && primeiroLado + terceiroLado > segundoLado){
            if(primeiroLado == segundoLado && primeiroLado == terceiroLado && segundoLado == terceiroLado){
                System.out.println("O triângulo é equilátero");
            } else if(primeiroLado != segundoLado && primeiroLado != terceiroLado && segundoLado != terceiroLado){
                System.out.println("O triângulo é escaleno");
            } else {
                System.out.println("O triângulo é isósceles");
            }
        } else {
            System.out.println("O triângulo é inválido");
        }

        scanner.close();
    }
}