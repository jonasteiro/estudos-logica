package modulo05_arrays_listas;

import java.util.ArrayList;
import java.util.Scanner;

public class Ex03DificilFiltroNotas {
    public static ArrayList<Double> notasAprovadas(ArrayList<Double> array){
        ArrayList<Double> notasAprovadas = new ArrayList<>();

        for(int i = 0; i < array.size(); i++){
            if(array.get(i) >= 7.0){
                notasAprovadas.add(array.get(i));
            }
        }

        return notasAprovadas;
    }

    public static ArrayList<Double> notasReprovadas(ArrayList<Double> array){
        ArrayList<Double> notasReprovadas = new ArrayList<>();

        for(int i = 0; i < array.size(); i++){
            if(array.get(i) < 7.0){
                notasReprovadas.add(array.get(i));
            }
        }

        return notasReprovadas;
    }

    public static double percentualAprovacao(ArrayList<Double> notasAprovadas, int quantidadeNotas){
        return ((double) notasAprovadas.size() / quantidadeNotas) * 100.0;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();

        System.out.print("Informe quantas notas gostaria: ");
        int quantidadeNotas = scanner.nextInt();

        for(int i = 0; i < quantidadeNotas; i++){
            System.out.print("Informe a " + (i + 1) + "º nota: ");
            double nota = scanner.nextDouble();
            notas.add(nota);
        }

        System.out.println("----- ----- ----- ----- -----");
        System.out.println("Notas aprovadas:");
        ArrayList<Double> notasAprovadas = notasAprovadas(notas);
        for(double nota : notasAprovadas){
            System.out.printf("A nota é %.1f%n", nota);
        }

        System.out.println();

        System.out.println("Notas reprovadas:");
        ArrayList<Double> notasReprovadas = notasReprovadas(notas);
        for(double nota : notasReprovadas){
            System.out.printf("A nota é %.1f%n", nota);
        }

        System.out.println("----- ----- ----- ----- -----");
        System.out.printf("O percentual foi de: %.1f%%%n", percentualAprovacao(notasAprovadas, quantidadeNotas));        scanner.close();
    }
}