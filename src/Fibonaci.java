
import java.util.Map;

public class Fibonaci {
    public long fibonaci(int n) {
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonaci(n - 1) + fibonaci(n - 2);
        }
    }

    //Complejidad: O(n), Espacio: O(n)
    private Map<Integer, Long> memo = new java.util.HashMap<>();

    public long fibonaciTD(int n) {
        if(n <= 1) 
            return n;
        if(memo.containsKey(n))
            return memo.get(n);

        long resultado = fibonaciTD(n-1) + fibonaciTD(n-2);
        memo.put(n, resultado);
        return resultado;
    }

    //Complejidad: O(n), Espacio: O(n) //Tabulacion
    public long fibonaciBU(int n) {
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        }

        long[] dp = new long[n + 1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }
    
    //Complejidad: O(n), Espacio: O(1) - óptima
    public long fibonaciOpt(int n) {
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        }
        long a = 1;
        long b = 0;

        for (long i = 2; i <= n; i++) {
            long temp = a + b;
            b = a;
            a = temp;
        }
        return a;
    }

}
