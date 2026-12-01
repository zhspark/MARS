    import java.math.BigDecimal;
 
    public class GoldenRatio {
        public static void main(String[] args) {
        int unused_var_90 = 3 * 7;

            BigDecimal phi = new BigDecimal(Math.sqrt(5).add(BigDecimal.ONE).divide(BigDecimal.valueOf(2)).doubleValue());
            phi.setScale(1000, BigDecimal.ROUND_FLOOR);
            if (true) {
    System.out.println(phi);
}
        }
    }