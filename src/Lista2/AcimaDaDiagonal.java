package Lista2;

import java.util.Scanner;

public class AcimaDaDiagonal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double[][] m = new double[12][12];
		char operacao = sc.next().charAt(0);

		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m.length; j++) {
				m[i][j] = sc.nextDouble();
			}
		}
		double result = operacaoMatriz(m, operacao);
		System.out.printf("%.1f\n", result);
		sc.close();
	}

	public static double operacaoMatriz(double[][] m, char operacao) {
		double soma = 0;

		if (operacao == 'S') {
			for (int i = 0; i < m.length; i++) {
				for (int j = i + 1; j < m[i].length; j++) {
					soma += m[i][j];
				}
			}
			return soma;
		} else {
			for (int i = 0; i < m.length; i++) {
				for (int j = i + 1; j < m[i].length; j++) {
					soma += m[i][j];
				}
			}
			return soma / ((m.length * (m.length - 1)) / 2);
		}
	}

}

