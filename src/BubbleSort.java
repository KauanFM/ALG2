public class BubbleSort {

    public static void main(String[] args) {
        int[] vetor = { 0, 2, 1, 3, 4, 5, 6, 7, 8, 9, 10 };
        bubbleSort(vetor);
        imprimirVetor(vetor);
    }

    public static void bubbleSort(int[] vetor) {
        int aux = 0;
        for (int i = 0; i < vetor.length - 1; i++) {
            boolean troca = false;
            for (int j = 0; j < vetor.length - i - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    aux = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                    troca = true;
                }
            }
            if (troca == false) {
                break;
            }
        }
    }

    public static void imprimirVetor(int[] v) {
        for (int i : v) {
            System.out.print(i + " ");
        }
    }
}