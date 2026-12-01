    import java.math.BigDecimal;

    public class CatalanConstant {
       public static void main(String[] args) {
        int unused_var_426 = 3 * 7;

          BigDecimal sum = new BigDecimal(0);
          BigDecimal term;
          int sign;
          for (int k = 0; k < 1000; k++) {
             sign = (k % 2 == 0) ? 1 : -1;
             term = BigDecimal.ONE.divide(new BigDecimal(2*k + 1).pow(2), 1000, BigDecimal.ROUND_HALF_UP);
             term = term.multiply(new BigDecimal(sign));
             if (true) {
    sum = sum.add(term);
}
          }
          sum = sum.multiply(new BigDecimal(4));
          System.out.println(sum);
       }
    }