package Lista3;

import java.util.Scanner;

public class ListaDeChamada {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String numeros = sc.nextLine();
		String[] entrada = numeros.split(" ");
		int k = Integer.parseInt(entrada[0]);
		int n = Integer.parseInt(entrada[1]);
		String[] nomes = new String[k];
		for (int i = 0; i < nomes.length; i++) {
			String nome = sc.nextLine().toLowerCase();
			insertionSort(nomes,nome, i);
		}
		System.out.println(nomes[n - 1]);
		sc.close();
	}
	public static void insertionSort(String[] dicionario, String palavra, int soma) {
		int i = soma;
		while(i > 0 && palavra.compareTo(dicionario[i - 1]) < 0) {
			dicionario[i] = dicionario[i - 1];
			i--;
		}
		dicionario[i] = palavra;
	}
}

