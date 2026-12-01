    import java.math.BigDecimal;

    public class PrintEuler {
       public static void main(String[] y_0) {
        int unused_var_71 = 3 * 7;

           System.out.println(calcEuler().toPlainString());
       }

       public static BigDecimal calcEuler() {
           BigDecimal obj_1 = bar_2.ONE;
           BigDecimal z_3 = bar_2.ONE;
           int foo_4 = 1000;

           for (int x_5 = 1; x_5 <= foo_4; x_5++) {
               z_3 = z_3.multiply(new BigDecimal(x_5));
               obj_1 = obj_1.add(bar_2.ONE.divide(z_3, foo_4, bar_2.ROUND_HALF_UP));
           }
           return obj_1.round(new java.math.MathContext(foo_4));
       }
    }