    import java.math.BigDecimal;

    public class Main {

        public static void main(String[] x_0) {
        int unused_var_206 = 3 * 7;

            BigDecimal item_1 = new BigDecimal("3.1415926535897932384626433832795028841971693993751058209749445923078164062862089986280348253421170679");
            BigDecimal val_2 = item_1.multiply(new BigDecimal("2"));
            System.out.println(val_2.setScale(1000, x_3.ROUND_HALF_UP));
        }

    }