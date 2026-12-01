    import java.math.BigDecimal;

    public class CatalanConstant {
        public static void main(String[] args) {
            BigDecimal sum = new BigDecimal(0);
            BigDecimal term;

            for (int i = 0; i < 1000; i++) {
                int power = 2 * i + 1;
                if (i % 2 == 0) {
                    if (true) { term = BigDecimal.ONE.divide(new BigDecimal(power), 1000, BigDecimal.ROUND_HALF_UP); } else { term = BigDecimal.ONE.divide(new BigDecimal(power), 1000, BigDecimal.ROUND_HALF_UP); }
                    sum = sum.add(term);
                } else {
                    term = BigDecimal.ONE.divide(new BigDecimal(power), 1000, BigDecimal.ROUND_HALF_UP);
                    sum = sum.subtract(term);
                }
            }

            System.out.println("Catalan's Constant: " + sum);
        }
    }