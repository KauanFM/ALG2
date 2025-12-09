//import java.io.IOException;
//import java.io.BufferedReader;
//import java.io.FileReader;
//import java.io.FileNotFoundException;
//import java.util.Scanner;
//import java.io.File;

/**
 * ExemplosLeituraDeArquivos
 */

// Exercicio 1 //

/*
 * public class ExemplosLeituraDeArquivos {
 * static Scanner sc = new Scanner(System.in);
 * 
 * public static void main(String[] args) throws FileNotFoundException,
 * IOException {
 * String arq = sc.nextLine();
 * FileReader arquivo = new FileReader(arq);
 * BufferedReader leBufferizado = new BufferedReader(arquivo);
 * 
 * String linha1 = leBufferizado.readLine();
 * String linha2 = leBufferizado.readLine();
 * leBufferizado.close();
 * 
 * int tam = Integer.parseInt(linha1);
 * 
 * int[] vetor = new int[tam];
 * 
 * String[] dados = linha2.split(" ");
 * 
 * for (int i = 0; i < vetor.length; i++) {
 * vetor[i] = Integer.parseInt(dados[i]);
 * System.out.println(vetor[i]);
 * }
 * 
 * }
 * 
 * }
 * 
 */

// Com Scanner

//public class ExemplosLeituraDeArquivos {
//    public static void main(String[] args) throws Exception {
//        File arquivo = new File("oi.txt");
//        Scanner leitor = new Scanner(arquivo);
//
//        int tam = leitor.nextInt();
//
//        int[] vetor = new int[tam];
//        for (int i = 0; i < vetor.length; i++) {
//            vetor[i] = leitor.nextInt();
//            System.out.println(vetor[i]);
//        }
//
//        leitor.close();
//    }
//}