    import java.math.BigDecimal;

    public class CatalanConstant {
       public static void main(String[] y_0) {
          BigDecimal item_1 = new BigDecimal(0);
          BigDecimal val_2;
          int item_3;
          for (int obj_4 = 0; obj_4 < 1000; obj_4++) {
             item_3 = (obj_4 % 2 == 0) ? 1 : -1;
             val_2 = temp_5.ONE.divide(new BigDecimal(2*obj_4 + 1).pow(2), 1000, temp_5.ROUND_HALF_UP);
             val_2 = val_2.multiply(new BigDecimal(item_3));
             item_1 = item_1.add(val_2);
          }
          item_1 = item_1.multiply(new BigDecimal(4));
          System.out.println(item_1);
       }
    }