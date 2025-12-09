public class Uniao {
    public static void main(String[] args) {
        int[] a = {3, 9, 11};
        int[] b = {2, 6, 1};
        String res = uniao(a, b);
        System.out.println(res);
    }

    public static String uniao(int[] a, int[] b) {
        String res = "";
        for (int i = 0; i < a.length; i++) {
            res += a[i] + " ";
        }
        for (int i = 0; i < b.length; i++) {
            boolean verifica = false;
            for (int j = 0; j < a.length; j++) {
                if (a[j] == b[i]) {
                    verifica = true;
                } 
            }
            if (verifica == false) {
                res += b[i] + " ";
            }
        }
        return res;
    }
}
