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
            scanner.nextLine();

            if(opcao == 1){
                System.out.print("Informe o nome do produto: ");
                String nomeItem = scanner.nextLine();
                nomeItem = nomeItem.toLowerCase();

                if(itensDaLista.isEmpty()){
                    itensDaLista.add(nomeItem);
                    System.out.println(nomeItem + " adicionado na lista!");
                } else {
                    boolean duplicata = false;
                    for(int i = 0; i < itensDaLista.size(); i++){
                        if(nomeItem.equals(itensDaLista.get(i))){
                            duplicata = true;
                            break;
                        }
                    }

                    if(!duplicata){
                        itensDaLista.add(nomeItem);
                        System.out.println(nomeItem + " adicionado na lista!");
                    } else {
                        System.out.println("É duplicata");
                    }
                }
            } else if(opcao == 2){
                System.out.print("Informe o nome do item: ");
                String nomeItemRemocao = scanner.nextLine();
                nomeItemRemocao = nomeItemRemocao.toLowerCase();

                boolean existe = false;
                for(int i = 0; i < itensDaLista.size(); i++){
                    if(nomeItemRemocao.equals(itensDaLista.get(i))){
                        existe = true;
                    }
                }

                if(existe){
                    itensDaLista.remove(nomeItemRemocao);
                    System.out.println(nomeItemRemocao + " removido da lista");
                } else {
                    System.out.println("Item não existe na lista");
                }
            } else if(opcao == 3){
                if(!itensDaLista.isEmpty()){
                    for(int i = 0; i < itensDaLista.size(); i++){
                        System.out.println((i + 1) + " - " + itensDaLista.get(i));
                    }
                } else {
                    System.out.println("A lista está vazia");
                }
            } else if(opcao != 4){
                System.out.println("Opção inválida");
            }
        } while(opcao != 4);

        scanner.close();
    }
}