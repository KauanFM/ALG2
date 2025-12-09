public class Recursividade {
    public static void main(String[] args) {
    	int[] v = {1,2,3,4,5};
    	int soma = soma(v, 0);
    	System.out.println("Soma = " + soma);
        long fib = fibonacci(5);
        System.out.println("Fib = " + fib);
        int mdc = mdc(42, 30);
        System.out.printf("MDC: %d\n", mdc);
        int prod = produto(2, 4);
        System.out.printf("PRODUTO: %d\n", prod);
        int rec = f_rec(5, 3);
        System.out.println(rec);
    }

    public static long fibonacci(int n) {
        if (n < 2) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int mdc(int m, int n) {
        if (n == 0) return m;
        return mdc(n, m % n);
    }

    public static int produto(int a, int b) {
        if (b == 1) 
            return a;
        return produto(a, b - 1) + a;
    }
    public static int soma(int[] v , int i) {
    	if(i == v.length) {
    		return 0;
    	}
    	return v[i] + soma(v, i + 1);
    }

    public static int buscaBinaria(int[] v, int x, int i, int f) {
        if (i > f) {
            return -1;
        }
        int m = (i + f) / 2;
        if (x < v[m]) {
            return buscaBinaria(v, x, i, m - 1);
        } else {
            return buscaBinaria(v, x, m + 1, f);
        }
    }

    public static int buscaLinear(int x, int[] v, int i) {
        if (i == v.length) {
            return -1;
        }
        if (x == v[i]) {
            return i;
        }
        return buscaLinear(x, v, i + 1);
    }

    public static int f_rec (int x, int y) {   
        if (x == 0)      
          return y;    
        return f_rec (x - 1, y + 1);  
    }

    public static int ProdutoRecursivo(int[] vetor, int n) {
        if (n == 0) {
            return 1;
        } else {
            return vetor[n - 1] * ProdutoRecursivo(vetor, n - 1);
        }
    }
    
}
