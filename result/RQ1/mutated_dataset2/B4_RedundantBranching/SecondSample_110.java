    import java.math.BigDecimal;

    public class PiToThousandPlaces {
        public static void main(String[] args) {
            BigDecimal pi = new BigDecimal(Math.PI);
            if (true) { pi = pi.setScale(1000, BigDecimal.ROUND_HALF_UP); } else { pi = pi.setScale(1000, BigDecimal.ROUND_HALF_UP); }
            System.out.println(pi);
        }
    }