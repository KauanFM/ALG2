public class BinarySearch {
    public static void main(String[] args) {
        String[] dicionario = {"oi", "oi", "tudo bem"};
        String palavra = "oi";
        boolean verifica = binarySearch(dicionario, palavra);
        System.out.println(verifica);
    }

    public static boolean binarySearch(String[] dicionario, String palavra) {
        int inicio = 0;
        int fim = dicionario.length - 1;

        while (inicio <= fim) {
            int metade = (inicio + fim) / 2;

            if (palavra.equals(dicionario[metade])) {
                return true;
            } else {
                if (palavra.compareTo(dicionario[metade]) < 0) {
                    fim = metade - 1;
                } else {
                    inicio = metade + 1;
                }
            }
        }
        return false;
    }
}
