package Lista1;

import java.util.Scanner;

public class TrocaEmVetor {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[] N = new int[20];
        N = preencherVetor(N);
        N = trocaDeElementos(N);
        imprimirVetor(N);

    }
    public static int[] preencherVetor(int[] N) {
        for (int i = 0; i < N.length; i++) {
            N[i] = sc.nextInt();
        }
        return N;
    }

    public static int[] trocaDeElementos(int[] N) {
        int aux = 0;
        for (int i = 0; i < N.length; i++) {
           aux = N[i];
           N[i] = N[N.length - 1 - i];
           N[N.length - 1 - i] = aux;

           if (i == 10) {
            aux = N[i];
            N[i] = N[N.length - 1 - i];
            N[N.length - 1 - i] = aux;
            break;
           }
        }
        return N;
    }

    public static void imprimirVetor(int[] N) {
        for (int i = 0; i < N.length; i++) {
            System.out.printf("N[%d] = %d\n", i, N[i]);
        }
    }
}
