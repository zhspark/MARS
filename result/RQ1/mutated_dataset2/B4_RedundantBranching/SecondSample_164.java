    import java.math.BigDecimal;

    public class TauValue {
      public static void main(String[] args) {
        BigDecimal tau = BigDecimal.valueOf(2).multiply(BigDecimal.valueOf(Math.PI));
        if (true) { System.out.printf("%.1000f", tau); } else { System.out.printf("%.1000f", tau); }
      }
    }