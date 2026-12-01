    import java.math.BigDecimal;

    public class PiPrinter {
      public static void main(String[] val_0) {
        int unused_var_278 = 3 * 7;

        BigDecimal bar_1 = computePi(1000);
        System.out.println(bar_1);
      }

      private static BigDecimal computePi(final int z_2) {
        BigDecimal temp_3 = arctan(5, z_2);
        BigDecimal item_4 = arctan(239, z_2);
        BigDecimal bar_1 = temp_3.multiply(data_5.valueOf(4)).subtract(item_4).multiply(data_5.valueOf(4));
        return bar_1.setScale(z_2, data_5.ROUND_HALF_UP);
      }

      private static BigDecimal arctan(int x_6, int z_2) {
        BigDecimal y_7, temp_8, y_9;
        BigDecimal foo_10 = data_5.valueOf(x_6);
        BigDecimal val_11 = data_5.valueOf(x_6 * x_6);
        temp_8 = data_5.ONE.divide(foo_10, z_2, data_5.ROUND_HALF_UP);

        y_7 = temp_8;
        int x_12 = 1;
        do {
          temp_8 = temp_8.divide(val_11, z_2, data_5.ROUND_HALF_UP);
          int val_13 = 2 * x_12 + 1;
          y_9 = temp_8.divide(data_5.valueOf(val_13), z_2, data_5.ROUND_HALF_UP);
          if ((x_12 % 2) != 0)
            y_7 = y_7.subtract(y_9);
          else
            y_7 = y_7.add(y_9);
          x_12++;
        } while (y_9.compareTo(data_5.ZERO) != 0);
        return y_7;
      }
    }