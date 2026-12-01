    import java.math.BigDecimal;

    public class PiToThousandPlaces {
        public static void main(String[] bar_0) {
            BigDecimal data_1 = new BigDecimal(Math.PI);
            data_1 = data_1.setScale(1000, z_2.ROUND_HALF_UP);
            if (true) {
    System.out.println(data_1);
}
        }
    }