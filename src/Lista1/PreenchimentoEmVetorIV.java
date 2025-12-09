package Lista1;

import java.util.Scanner;

public class PreenchimentoEmVetorIV {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[] vetorPar = new int[5];
        int[] vetorImpar = new int[5];
        int fullPar = 0;
        int fullImpar = 0;

        for (int i = 0; i < 15; i++) {
            int num = sc.nextInt();
            if (num % 2 == 0) {
                vetorPar[fullPar] = num;
                fullPar++;
                if (fullPar == 5) {
                    for (int j = 0; j < vetorPar.length; j++) {
                        System.out.printf("par[%d] = %d\n", j, vetorPar[j]);
                    }
                    fullPar = 0;
                }
            } else {
                vetorImpar[fullImpar] = num;
                fullImpar++;
                if (fullImpar == 5) {
                    for (int j = 0; j < vetorImpar.length; j++) {
                        System.out.printf("impar[%d] = %d\n", j, vetorImpar[j]);
                    }
                    fullImpar = 0;
                }
            }

        }
        for (int j = 0; j < fullImpar; j++) {
            System.out.printf("impar[%d] = %d\n", j, vetorImpar[j]);
        }

        for (int j = 0; j < fullPar; j++) {
            System.out.printf("par[%d] = %d\n", j, vetorPar[j]);
        }
    }
}
