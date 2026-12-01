    import java.math.BigDecimal;

    public class Main {
        public static void main(String[] x_0) {
        int unused_var_305 = 3 * 7;

            BigDecimal foo_1 = foo_2.ONE;
            BigDecimal x_3 = foo_2.ONE;

            for(int y_4 = 1; y_4 <= 1000; y_4++) {
                x_3 = x_3.multiply(foo_2.valueOf(y_4));
                foo_1 = foo_1.add(foo_2.ONE.divide(x_3, 1000, foo_2.ROUND_HALF_UP));
            }

            System.out.println(foo_1);
        }
    }