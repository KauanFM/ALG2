package Lista3;

import java.util.Scanner;

public class OrdenacaoPorTamanho {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		ordenandoFrases();
	}
	
	public static void ordenandoFrases() {
		int casoDeTeste = sc.nextInt();
		sc.nextLine();
		for (int i = 0; i < casoDeTeste; i++) {
			String[] conjunto = sc.nextLine().split(" ");
			ordenarVetor(conjunto);
			imprimirVetor(conjunto);
		}
	}
	
	public static void ordenarVetor(String[] conjunto) {
		for (int i = 0; i < conjunto.length - 1; i++) {
			for (int j = 0; j < conjunto.length - i - 1; j++) {
				if (conjunto[j].length() < conjunto[j + 1].length()) {
					String aux = conjunto[j];
					conjunto[j] = conjunto[j + 1];
					conjunto[j + 1] = aux;
				}
			}
		}
	}
	
	public static void imprimirVetor(String[] vetor) {
		for (int i = 0; i < vetor.length; i++) {
			if(i == vetor.length - 1) {
				System.out.print(vetor[i]);
			} else {
				System.out.print(vetor[i] + " ");
			}
		}
		System.out.println();
	}

}
