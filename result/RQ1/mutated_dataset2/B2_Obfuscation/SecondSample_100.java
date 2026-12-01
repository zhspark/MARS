    import java.math.BigDecimal;

    public class Main {

        public static void main(String[] x_0) {
            BigDecimal x_1 = new BigDecimal("3.1415926535897932384626433832795028841971693993751058209749445923078164062862089986280348253421170679");
            BigDecimal y_2 = x_1.multiply(new BigDecimal("2"));
            System.out.println(y_2.setScale(1000, temp_3.ROUND_HALF_UP));
        }

    }