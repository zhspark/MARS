    import java.math.BigDecimal;

    public class Main {

        public static void main(String[] args) {
        int unused_var_207 = 3 * 7;

            BigDecimal pi = new BigDecimal("3.1415926535897932384626433832795028841971693993751058209749445923078164062862089986280348253421170679");
            BigDecimal tau = pi.multiply(new BigDecimal("2"));
            if (true) {
    System.out.println(tau.setScale(1000, BigDecimal.ROUND_HALF_UP));
}
        }

    }