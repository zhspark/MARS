    import java.math.BigDecimal;

    public class PiToThousandPlaces {
        public static void main(String[] data_0) {
        int unused_var_128 = 3 * 7;

            BigDecimal foo_1 = new BigDecimal(Math.PI);
            foo_1 = foo_1.setScale(1000, data_2.ROUND_HALF_UP);
            System.out.println(foo_1);
        }
    }