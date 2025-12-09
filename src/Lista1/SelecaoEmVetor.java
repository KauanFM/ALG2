package Lista1;

import java.util.Scanner;

public class SelecaoEmVetor {;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        double[] A = new double[100];
        A = vetorRandomico(A);
        imprimirVetor(A);
    }

    public static double[] vetorRandomico(double[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = sc.nextDouble();
        }
        return vetor;
    }

    public static void imprimirVetor(double[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] <= 10.0) {
                System.out.printf("A[%d] = %.1f\n", i, vetor[i]);
            }
        }
    }
}