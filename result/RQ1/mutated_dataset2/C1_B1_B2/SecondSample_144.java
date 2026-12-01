    import java.math.BigDecimal;

    public class CatalanConstant {
       public static void main(String[] x_0) {
        int unused_var_425 = 3 * 7;

          BigDecimal y_1 = new BigDecimal(0);
          BigDecimal temp_2;
          int x_3;
          for (int data_4 = 0; data_4 < 1000; data_4++) {
             x_3 = (data_4 % 2 == 0) ? 1 : -1;
             temp_2 = obj_5.ONE.divide(new BigDecimal(2*data_4 + 1).pow(2), 1000, obj_5.ROUND_HALF_UP);
             temp_2 = temp_2.multiply(new BigDecimal(x_3));
             y_1 = y_1.add(temp_2);
          }
          y_1 = y_1.multiply(new BigDecimal(4));
          System.out.println(y_1);
       }
    }