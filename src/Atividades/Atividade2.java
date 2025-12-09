package Atividades;

import java.io.File;
import java.util.Scanner;

public class Atividade2 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        /*
         * Chamará a função que vai ler o arquivo e fará um tratamento, se tiver mais de
         * 1000 palavra
         * dentro do arquivo, será informado que excedeu o limite e para o usuário
         * tentar novamente.
         */
        try {
            lerArquivo();
        } catch (Exception e) {
            String erro = e.getMessage();
            if (erro.contains("Index 1000 out of bounds for length 1000")) {
                System.out.println("Quantidade de palavras excedida, o máximo é 1000. Tente novamente");
            }
        }
    }

    public static void lerArquivo() throws Exception {

        // Vai pegar o arquivo e ser colocado dentro do Leitor.//
        File arquivo = new File("C:\\Users\\kauan\\Documents\\Projetos\\Eclipse\\ALG2\\src\\Atividades\\arquivo.txt");
        Scanner leitor = new Scanner(arquivo);

        // Lendo o Arquivo //
        String[] dicionario = new String[1000];

        /*
         * Enquanto estiver linha para ler no arquivo txt, vai ler, transformar em
         * toLowerCase
         * e vai fazer uma verificação dentro do dicionário, se não houver, será
         * inserido
         * no dicionário em ordem alfabética e irá iterar a variável qntPalavras, que
         * significa
         * Quantidade de Palavras.
         */
        int qntPalavras = 0;
        while (leitor.hasNext()) {
            String palavra = leitor.next().toLowerCase();
            boolean verificarPalavra = binarySearch(dicionario, palavra, qntPalavras);
            if (verificarPalavra != true) {
                insertionSort(dicionario, palavra, qntPalavras);
                qntPalavras++;
            }
        }

        // Fecha o arquivo, imprime o dicionário e retorna o próprio. //
        leitor.close();
        imprimirDicionario(dicionario, qntPalavras);

    }

    // Essa função é responsável por buscar a palavra atual lida pelo Leitor do
    // arquivo através da busca binária.//
    public static boolean binarySearch(String[] dicionario, String palavra, int qntPalavras) {
        int inicio = 0;
        int fim = qntPalavras - 1;

        // Enquanto o início for menor que o fim, irá dividir o vetor na metade para
        // procurar a atual palavra lida pelo Leitor.//
        while (inicio <= fim) {
            int metade = (inicio + fim) / 2;

            // Se achar, vai retornar que existe, ou seja, TRUE.//
            if (palavra.equals(dicionario[metade])) {
                return true;
            } else {
                if (palavra.compareTo(dicionario[metade]) < 0) {
                    fim = metade - 1;
                } else {
                    inicio = metade + 1;
                }
            }
        }
        // Caso não ache, retorna FALSE.//
        return false;
    }

    /*
     * Essa função será responsável por inserir a palavra no dicionário em ordem
     * alfabética.
     */
    public static void insertionSort(String[] dicionario, String palavra, int qntPalavras) {

        // Se o dicionário no índice 0 for igual a NULL, a palavra entrará no dicionário
        // automáticamente//
        if (dicionario[0] == null) {
            dicionario[0] = palavra;
        }

        /*
         * Enquanto o i for maior que 0 e a palavra atual lida pelo leitor
         * vier antes que anterior no dicionario, será deslocado até sua
         * devida posição.
         */
        int i = qntPalavras;
        while (i > 0 && palavra.compareTo(dicionario[i - 1]) < 0) {
            if (qntPalavras == 1001) {
                System.out.println("Quantidade de palavras excedida");
                break;
            }
            dicionario[i] = dicionario[i - 1];
            i--;
        }
        dicionario[i] = palavra;
    }

    /*
     * Essa função irá imprimir o dicionário pela quantidade de palavras contidas no
     * próprio.
     * A ideia de chamar essa função dentro da função lerArquivo é para diminuir a
     * quantidade
     * de passos, usando a variável qntPalavras em vez do tamanho do vetor.
     */
    public static void imprimirDicionario(String[] dicionario, int qntPalavras) {
        for (int i = 0; i < qntPalavras; i++) {
            System.out.println(dicionario[i]);
        }
        System.out.println("Total de palavras diferentes no dicionario = " + qntPalavras);
    }

}
