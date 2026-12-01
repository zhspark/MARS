    import java.math.BigDecimal;

    public class Main {
        public static void main(String[] args) {
            BigDecimal e = BigDecimal.ONE;
            BigDecimal factorial = BigDecimal.ONE;

            for(int i = 1; i <= 1000; i++) {
                if (true) { factorial = factorial.multiply(BigDecimal.valueOf(i)); } else { factorial = factorial.multiply(BigDecimal.valueOf(i)); }
                e = e.add(BigDecimal.ONE.divide(factorial, 1000, BigDecimal.ROUND_HALF_UP));
            }

            System.out.println(e);
        }
    }