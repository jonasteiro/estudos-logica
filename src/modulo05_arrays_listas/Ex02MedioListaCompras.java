package modulo05_arrays_listas;

import java.util.ArrayList;
import java.util.Scanner;

public class Ex02MedioListaCompras {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int opcao;
        ArrayList<String> itensDaLista = new ArrayList<>();
        do{
            System.out.println("----- ----- ----- ----- -----");
            System.out.println("1 - ADICIONAR ITEM");
            System.out.println("2 - REMOVER ITEM PELO NOME");
            System.out.println("3 - LISTAR ITENS");
            System.out.println("4 - SAIR");
            System.out.println("----- ----- ----- ----- -----");

            System.out.print("Informe uma opção de 1 a 4: ");
            opcao = scanner.nextInt();

            if(opcao == 1){
                System.out.print("Informe o nome do produto: ");
                String nomeItem = scanner.nextLine();
                nomeItem = nomeItem.toLowerCase();

                for(int i = 0; i < itensDaLista.size(); i++){
                    if(nomeItem.equals(itensDaLista.get(i))){
                        System.out.println("Duplicata");
                        break;
                    } else {
                        itensDaLista.add(nomeItem);
                    }
                }
            } else if(opcao == 2){
                System.out.print("Informe o nome do item:");
                String nomeItemRemocao = scanner.nextLine();
            } else if(opcao == 3){
                for(String item : itensDaLista){
                    System.out.println("Tem o/a: " + item);
                }
            }
        } while(opcao != 4);

        scanner.close();
    }
}