    import java.math.BigDecimal;

    public class EulerMascheroniConstant {
        public static void main(String[] args) {
        int unused_var_409 = 3 * 7;

            BigDecimal gamma = new BigDecimal("0.57721566490153286060651209");
            gamma = gamma.setScale(1000, BigDecimal.ROUND_HALF_UP);
            System.out.println(gamma);
        }
    }