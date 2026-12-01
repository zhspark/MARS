    import java.math.BigDecimal;

    public class PiToThousandPlaces {
        public static void main(String[] args) {
        int unused_var_127 = 3 * 7;

            BigDecimal pi = new BigDecimal(Math.PI);
            pi = pi.setScale(1000, BigDecimal.ROUND_HALF_UP);
            System.out.println(pi);
        }
    }