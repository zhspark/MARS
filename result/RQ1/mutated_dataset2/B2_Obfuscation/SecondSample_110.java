    import java.math.BigDecimal;

    public class PiToThousandPlaces {
        public static void main(String[] foo_0) {
            BigDecimal temp_1 = new BigDecimal(Math.PI);
            temp_1 = temp_1.setScale(1000, val_2.ROUND_HALF_UP);
            System.out.println(temp_1);
        }
    }