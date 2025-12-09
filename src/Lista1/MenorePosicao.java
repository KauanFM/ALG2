package Lista1;

import java.util.Scanner;

public class MenorePosicao {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int tam = sc.nextInt();
       int[] X = new int[tam];

       for (int i = 0; i < X.length; i++) {
            X[i] = sc.nextInt();
       }

       int menorValor = X[0];
       int posicao = 0;

       for (int i = 1; i < X.length; i++) {
            if (X[i] < menorValor) {
                menorValor = X[i];
                posicao = i;
            }
       }

       System.out.println("Menor valor: " + menorValor);
       System.out.println("Posicao: " + posicao);
       sc.close();
    }
}
