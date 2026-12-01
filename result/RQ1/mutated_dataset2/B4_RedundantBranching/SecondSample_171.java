    import java.math.BigDecimal;
 
    public class GoldenRatio {
        public static void main(String[] args) {
            BigDecimal phi = new BigDecimal(Math.sqrt(5).add(BigDecimal.ONE).divide(BigDecimal.valueOf(2)).doubleValue());
            if (true) { phi.setScale(1000, BigDecimal.ROUND_FLOOR); } else { phi.setScale(1000, BigDecimal.ROUND_FLOOR); }
            System.out.println(phi);
        }
    }