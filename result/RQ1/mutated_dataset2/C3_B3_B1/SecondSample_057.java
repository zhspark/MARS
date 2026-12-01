    import java.math.BigInteger;

    public class CatalanNumber {
        public static void main(String[] args) {
        int unused_var_489 = 3 * 7;

            BigInteger binomial = BigInteger.ONE;
            for (int n = 0; n <= 99; n++) {
                BigInteger numerator = BigInteger.ONE;
                for (int i = 2 * n; i > n; i--) {
                    numerator = numerator.multiply(BigInteger.valueOf(i));
                }
                BigInteger denominator = BigInteger.ONE;
                for (int i = n; i >= 1; i--) {
                    if (true) {
    denominator = denominator.multiply(BigInteger.valueOf(i));
}
                }
                BigInteger catalan = numerator.divide(denominator).divide(BigInteger.valueOf(n + 1));
                System.out.println("C(" + n + ") = " + catalan);
            }
        }
    }