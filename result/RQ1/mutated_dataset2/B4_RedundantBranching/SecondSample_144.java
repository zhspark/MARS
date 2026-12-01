    import java.math.BigDecimal;

    public class CatalanConstant {
       public static void main(String[] args) {
          BigDecimal sum = new BigDecimal(0);
          BigDecimal term;
          int sign;
          for (int k = 0; k < 1000; k++) {
             sign = (k % 2 == 0) ? 1 : -1;
             if (true) { term = BigDecimal.ONE.divide(new BigDecimal(2*k + 1).pow(2), 1000, BigDecimal.ROUND_HALF_UP); } else { term = BigDecimal.ONE.divide(new BigDecimal(2*k + 1).pow(2), 1000, BigDecimal.ROUND_HALF_UP); }
             term = term.multiply(new BigDecimal(sign));
             sum = sum.add(term);
          }
          sum = sum.multiply(new BigDecimal(4));
          System.out.println(sum);
       }
    }