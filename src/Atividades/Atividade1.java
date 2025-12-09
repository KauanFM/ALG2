package Atividades;

/*
Entrega a Atividade 1 - Algoritmos e Programação II

Eu,

Kauan Feitoza Mendes

declaro que

todas as respostas são fruto de meu próprio trabalho,
não copiei respostas de colegas externos,
não disponibilizei minhas respostas para colegas externos e
não realizei qualquer outra atividade desonesta para me beneficiar ou prejudicar outros.
*/

import java.util.Random;
import java.util.Scanner;

public class Atividade1 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        /* Vetor inicialmente nulo, pra que seja preenchido no futuro */
        int[] vetor = null;

        do {
            Menu();
            System.out.print("Digite a opcao: ");
            int opcao = sc.nextInt();

            /* Switch principal do programa, dependendo da opção, se o vetor for nulo, um aviso 
            aparecerá pedindo pra que o vetor seja inicializado. Outro ponto importante é a decisão 
            de continuar o programa, se for diferente de sim, uma mensagem aparecerá informando o 
            usuário que está utilizando que o programa está sendo encerrado. */
            switch (opcao) {
                case 1:
                    System.out.print("Digite o tamanho do vetor: ");
                    int tamanho = sc.nextInt();
                    System.out.println("Digite o maximo de valores aleatorios que sera gerado");
                    int maxRandom = sc.nextInt();
                    vetor = inicializarVetor(tamanho, maxRandom);
                    limparTela();
                    System.out.println("Vetor inicializado com sucesso!");
                    break;

                case 2:
                    if (vetor != null) {
                        System.out.println();
                        imprimirVetor(vetor);
                        System.out.println();
                        System.out.println();
                        System.out.println("Deseja continuar?");
                        System.out.print("S/N: ");
                        String opcao2 = sc.next();
                        if (opcao2.equalsIgnoreCase("S")) {
                            limparTela();
                        } else {
                            System.out.println();
                            System.out.println("Encerrando.");
                            return;
                        }
                    } else {
                        limparTela();
                        System.out.println("Vetor nao foi inicializado. Por favor, escolha a opção 1 para inicializar o vetor.");
                    }
                    break;

                case 3:
                    if (vetor != null) {
                        System.out.print("Digite o numero da busca: ");
                        int busca = sc.nextInt();
                        int resultado = verificarNumeroVetor(vetor, busca);
                        System.out.println();
                        System.out.println("Resultado: " + resultado);
                        imprimirVetor(vetor);
                        System.out.println();
                        System.out.println();
                        System.out.println("Deseja continuar?");
                        System.out.print("S/N: ");
                        String opcao2 = sc.next();
                        if (opcao2.equalsIgnoreCase("S")) {
                            limparTela();
                        } else {
                            System.out.println();
                            System.out.println("Encerrando.");
                            return;
                        }
                    } else {
                        limparTela();
                        System.out.println("Vetor nao foi inicializado. Por favor, escolha a opção 1 para inicializar o vetor.");
                    }
                    break;

                case 4:
                    if (vetor != null) {
                        int resultado = verificarMaiorNumeroVetor(vetor);
                        System.out.println();
                        System.out.println("O maior numero é " + resultado);
                        imprimirVetor(vetor);
                        System.out.println();
                        System.out.println();
                        System.out.println("Deseja continuar?");
                        System.out.print("S/N: ");
                        String opcao2 = sc.next();
                        if (opcao2.equalsIgnoreCase("S")) {
                            limparTela();
                        } else {
                            System.out.println();
                            System.out.println("Encerrando.");
                            return;
                        }
                    } else {
                        limparTela();
                        System.out.println("Vetor nao foi inicializado. Por favor, escolha a opção 1 para inicializar o vetor.");
                    }
                    break;

                case 5:
                    if (vetor != null) {
                        int resultado = mediaNumerosPares(vetor);
                        System.out.println();
                        System.out.println("A média é : " + resultado);
                        imprimirVetor(vetor);
                        System.out.println();
                        System.out.println();
                        System.out.println("Deseja continuar?");
                        System.out.print("S/N: ");
                        String opcao2 = sc.next();
                        if (opcao2.equalsIgnoreCase("S")) {
                            limparTela();
                        } else {
                            System.out.println();
                            System.out.println("Encerrando.");
                            return;
                        }
                    } else {
                        limparTela();
                        System.out.println("Vetor nao foi inicializado. Por favor, escolha a opção 1 para inicializar o vetor.");
                    }
                    break;

                case 6:
                    if (vetor != null) {
                        double result = percentualNumerosImpares(vetor);
                        System.out.println();
                        System.out.printf("O percentual é : %.0f%%\n", result);
                        imprimirVetor(vetor);
                        System.out.println();
                        System.out.println();
                        System.out.println("Deseja continuar?");
                        System.out.print("S/N: ");
                        String opcao2 = sc.next();
                        if (opcao2.equalsIgnoreCase("S")) {
                            limparTela();
                        } else {
                            System.out.println();
                            System.out.println("Encerrando.");
                            return;
                        }
                    } else {
                        limparTela();
                        System.out.println("Vetor nao foi inicializado. Por favor, escolha a opção 1 para inicializar o vetor.");
                    }
                    break;

                case 7:
                    if (vetor != null) {
                        double resultado = mediaCentralizada(vetor);
                        System.out.println();
                        if (resultado == 0) {
                            System.out.println("O vetor deve ter pelo menos 3 números inteiros para realizar o calculo");
                        }
                        System.out.printf("Resultado: %.1f\n", resultado);
                        imprimirVetor(vetor);
                        System.out.println();
                        System.out.println();
                        System.out.println("Deseja continuar?");
                        System.out.print("S/N: ");
                        String opcao2 = sc.next();
                        if (opcao2.equalsIgnoreCase("S")) {
                            limparTela();
                        } else {
                            System.out.println();
                            System.out.println("Encerrando.");
                            return;
                        }
                    } else {
                        limparTela();
                        System.out.println("Vetor nao foi inicializado. Por favor, escolha a opção 1 para inicializar o vetor.");
                    }
                    break;

                case 8:
                    if (vetor != null) {
                        System.out.print("Digite o numero da busca: ");
                        int busca = sc.nextInt();
                        boolean result = verificarDoisNumerosExistentes(vetor, busca);
                        System.out.println();
                        System.out.println(result);
                        imprimirVetor(vetor);
                        System.out.println();
                        System.out.println();
                        System.out.println("Deseja continuar?");
                        System.out.print("S/N: ");
                        String opcao2 = sc.next();
                        if (opcao2.equalsIgnoreCase("S")) {
                            limparTela();
                        } else {
                            System.out.println();
                            System.out.println("Encerrando.");
                            return;
                        }
                    } else {
                        limparTela();
                        System.out.println("Vetor nao foi inicializado. Por favor, escolha a opção 1 para inicializar o vetor.");
                    }
                    break;

                default:
                    limparTela();
                    System.out.println("Opcao inválida, tente novamente");
                    break;
            }
        } while (true); // Loop do programa //

    }

    // Menu principal do programa, para mais organização //
    public static void Menu() {
        System.out.println();
        System.out.println("--------------------------- ATIVIDADE 1 ----------------------------");
        System.out.println("|=======================  Escolha a opcao  ========================|");
        System.out.println("|                                                                  |");
        System.out.println("|[1] Inicializar o vetor com números aleatórios                    |");
        System.out.println("|[2] Imprimir o vetor                                              |");
        System.out.println("|[3] Verificar se um determinado número está contido no vetor      |");
        System.out.println("|[4] Buscar o maior número armazenado no vetor                     |");
        System.out.println("|[5] Calcular a média dos números pares armazenados no vetor       |");
        System.out.println("|[6] Calcular o percentual dos números ímpares armazenados no vetor|");
        System.out.println("|[7] Calcula a média centralizada dos números armazenados no vetor |");
        System.out.println("|[8] Verificar se há dois números diferentes em posições distintas,|");
        System.out.println("|que somados é igual ao valor informado                            |");
        System.out.println("|                                                                  |");
        System.out.println("|==================================================================|");
        System.out.println("--------------------------------------------------------------------\n");
    }

    // [1] Função que inicializa o vetor, que apenas inicia com números positivos //
    public static int[] inicializarVetor(int tamanho, int maxRandom) {
        Random rnd = new Random();
        int[] vetor = new int[tamanho];
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = rnd.nextInt(1, maxRandom + 1);
        }
        return vetor;
    }

    // [2] Função que imprime o vetor //
    public static void imprimirVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            if (i == vetor.length - 1) {
                System.out.print(vetor[i]);
            } else {
                System.out.print(vetor[i] + " - ");
            }
        }
    }

    // [3] Função que verifica um numero no vetor solicitado pelo usuario //
    public static int verificarNumeroVetor(int[] vetor, int busca) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == busca) {
                return i;
            }
        }
        //Retorna -1 caso o valor não esteja no vetor //
        return -1;
    }

    // [4] Função que verifica o maior numero do vetor //
    public static int verificarMaiorNumeroVetor(int[] vetor) {
        int maior = vetor[0];
        for (int i = 0; i < vetor.length; i++) {
            if (maior < vetor[i]) {
                maior = vetor[i];
            }
        }
        return maior;
    }

    // [5] Função que calcula a média dos numeros pares armazenados no vetor //
    public static int mediaNumerosPares(int[] vetor) {
        int somaP = 0; // Soma dos numeros pares //
        int qntNumP = 0; // Quantidade de numeros pares //

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 2 == 0) {
                somaP += vetor[i];
                qntNumP += 1;
            }
        }

        int resultado = somaP / qntNumP;

        return resultado;
    }

    // [6] Função que calcula o percentual dos numeros impares armazenados no vetor
    // //
    public static double percentualNumerosImpares(int[] vetor) {
        double qntNumImp = 0;

        /* Percorre o vetor linearmente somando a quantidade de números impares */
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 2 == 1) {
                qntNumImp += 1;
            }
        }

        double resultado = qntNumImp / vetor.length * 100;

        return resultado;
    }

    // [7] Função que calcula a média centralizada dos números armazenados no vetor
    public static double mediaCentralizada(int[] vetor) {
        int maior = vetor[0];
        int menor = vetor[0];
        int soma = 0;

        /* Se o tamanho do vetor for menor que 3, não tem como realizar o calculo 
        e será retornado 0 como resultado.*/
        if (vetor.length < 3) {
            return 0;
        }

        /* Se o tamanho do vetor for igual a 3, não tem como realizar o calculo, 
        mas será retornado o valor central do vetor.*/
        if (vetor.length == 3) {
            return vetor[1];
        }

        /* Verificação do maior e menor número armazenado no vetor. */
        for (int i = 0; i < vetor.length; i++) {
            if (maior < vetor[i]) {
                maior = vetor[i];
            }
            if (menor > vetor[i]) {
                menor = vetor[i];
            }
        }

        /* Somatória dos números diferentes do maior e menor valor dentro do vetor */
        for (int j = 0; j < vetor.length; j++) {
            if (vetor[j] != maior && vetor[j] != menor) {
                soma += vetor[j];
            }
        }

        /* Transformando o resultado em número decimal, para ter mais precisão
        no resultado final */ 
        double result = (double) soma / (vetor.length - 2);

        return result;
    }

    /* [8] Função que verifica se existe no vetor dois números em posições distintas,
    que somados tem como resultado o valor informado por parâmetro à função */
    public static boolean verificarDoisNumerosExistentes(int[] vetor, int busca) {
        for (int i = 0; i < vetor.length; i++) {
            for (int j = 0; j < vetor.length; j++) {
                if (vetor[i] + vetor[j] == busca) {
                    return true;
                }
            }
        }
        return false;
    }

    // Função de limpar tela opcional //
    public static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
