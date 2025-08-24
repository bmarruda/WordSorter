package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    //Método para deixar a primeira letra maiúscula

    private static String capitalize(String palavra) {
        if (palavra == null || palavra.isEmpty()) {
            return palavra; //retorna a palavra sem alterações se for nula ou vazia
        }
        return palavra.substring(0, 1).toUpperCase() + palavra.substring(1);
    }

    public static void main(String[] agrs) throws FileNotFoundException {
        ArrayList<String> lista = new ArrayList<>();
        File arquivo = new File("palavras.txt");
        Scanner leitor = new Scanner(arquivo);

        // Ler todas as linhas do arquivo e adicionar à lista
        while (leitor.hasNextLine()) {
            String palavra = leitor.nextLine();
            lista.add(palavra);
        }
        leitor.close();

        // Bubblo Sort: ordenar a lista em ordem ignorando maiúsculas/minúsculas
        for (int i = 0; i < lista.size() - 1; i++){
            for (int j = 0; j < lista.size() - 1 - i; j++ ){
                // compara palavras vizinhas ignorando maiúsculas/minúsculas
                if (lista.get(j).trim().compareToIgnoreCase(lista.get(j + 1).trim()) > 0) {
                    String temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }

        for (String palavra : lista){
            System.out.println(capitalize(palavra.trim()));
        }
        PrintWriter escritor = new PrintWriter("Glosario.txt");
        for (String palavra : lista){
            escritor.println(capitalize(palavra.trim()));
        }
        escritor.close();

        System.out.println("Palavras ordenadas com sucesso");
    }
}