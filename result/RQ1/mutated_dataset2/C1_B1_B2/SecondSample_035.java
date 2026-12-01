    import java.math.BigDecimal;

    public class Main {

      public static void main(String[] x_0) {
        int unused_var_41 = 3 * 7;


        BigDecimal obj_1 = new BigDecimal(2);
        BigDecimal item_2 = val_3.valueOf(Math.sqrt(2));
        BigDecimal data_4 = val_3.valueOf(1).divide(val_3.valueOf(10).pow(1000));

        while (item_2.subtract(obj_1.divide(item_2, 1000, val_3.ROUND_HALF_UP)).abs().compareTo(data_4) == 1) {
          item_2 = obj_1.divide(item_2, 1000, val_3.ROUND_HALF_UP);
        }

        System.out.println(item_2.setScale(1000, val_3.ROUND_HALF_UP));
      }
    }