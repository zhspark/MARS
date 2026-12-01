    import java.math.BigDecimal;

    public class CatalanConstant {
       public static void main(String[] x_0) {
          BigDecimal x_1 = new BigDecimal(0);
          BigDecimal bar_2;
          int obj_3;
          for (int obj_4 = 0; obj_4 < 1000; obj_4++) {
             obj_3 = (obj_4 % 2 == 0) ? 1 : -1;
             if (true) {
    bar_2 = y_5.ONE.divide(new BigDecimal(2*obj_4 + 1).pow(2), 1000, y_5.ROUND_HALF_UP);
}
             bar_2 = bar_2.multiply(new BigDecimal(obj_3));
             x_1 = x_1.add(bar_2);
          }
          x_1 = x_1.multiply(new BigDecimal(4));
          System.out.println(x_1);
       }
    }