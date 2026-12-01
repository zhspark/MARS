    import java.math.BigDecimal;

    public class PrintEuler {
       public static void main(String[] temp_0) {
           System.out.println(calcEuler().toPlainString());
       }

       public static BigDecimal calcEuler() {
           BigDecimal foo_1 = foo_2.ONE;
           BigDecimal y_3 = foo_2.ONE;
           int bar_4 = 1000;

           for (int bar_5 = 1; bar_5 <= bar_4; bar_5++) {
               y_3 = y_3.multiply(new BigDecimal(bar_5));
               foo_1 = foo_1.add(foo_2.ONE.divide(y_3, bar_4, foo_2.ROUND_HALF_UP));
           }
           return foo_1.round(new java.math.MathContext(bar_4));
       }
    }