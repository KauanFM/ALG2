package Lista2;

import java.util.Scanner;

public class ColunaNaMatriz {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double[][] m = new double[12][12];
		int coluna = sc.nextInt();
		String operacao = sc.next().toUpperCase();

		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[0].length; j++) {
				m[i][j] = sc.nextDouble();
			}
		}

		double result = operacaoMatriz(m, coluna, operacao);
		System.out.printf("%.1f\n", result);

		sc.close();
	}

	public static double operacaoMatriz(double[][] m, int coluna, String operacao) {
		double soma = 0;
		double media = 0;

		if (operacao.equals("S")) {
			for (int i = 0; i < 12; i++) {
				for (int j = 0; j < 12; j++) {
					if (j == coluna) {
						soma += m[i][j];
					}
				}
			}
			return soma;
		}

		if (operacao.equals("M")) {
			for (int i = 0; i < 12; i++) {
				for (int j = 0; j < 12; j++) {
					if (j == coluna) {
						soma += m[i][j];
					}
				}
			}
			media = soma / 12;
			return media;
		}
		return -1;
	}
}