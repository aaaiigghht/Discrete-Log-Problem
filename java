import java.util.*;
import java.math.BigInteger;

class Solution {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long G = in.nextLong();
        long H = in.nextLong();
        long Q = in.nextLong();

        long m = (long) Math.ceil(Math.sqrt(Q));
        Map<Long, Long> table = new HashMap<>();

        // малі кроки
        long value = 1;

        for (long j = 0; j < m; j++) {
            table.putIfAbsent(value, j);
            value = mul(value, G, Q);
        }

        // обернений множник
        BigInteger mod = BigInteger.valueOf(Q);

        long factor = BigInteger.valueOf(G)
                .modPow(BigInteger.valueOf(m), mod)
                .modInverse(mod).longValue();

        // великі кроки
        value = H;

        for (long i = 0; i <= m; i++) {
            if (table.containsKey(value)) {
                System.out.println(i * m + table.get(value));
                return;
            }

            value = mul(value, factor, Q);
        }

        System.out.println(-1);
    }

    // множення за модулем без переповнення
    static long mul(long a, long b, long q) {
        return BigInteger.valueOf(a)
                .multiply(BigInteger.valueOf(b))
                .mod(BigInteger.valueOf(q))
                .longValue();
    }
}
