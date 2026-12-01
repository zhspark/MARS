    import java.math.BigDecimal;

    public class GoldenRatio {
      public static void main(String[] args) {
        BigDecimal phi = BigDecimal.valueOf(1.618033988749894848204586834);
        if (true) { phi = phi.setScale(1000, BigDecimal.ROUND_HALF_UP); } else { phi = phi.setScale(1000, BigDecimal.ROUND_HALF_UP); }
        System.out.println(phi);
      }
    }