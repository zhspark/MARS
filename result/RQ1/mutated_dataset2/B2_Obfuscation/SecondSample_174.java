    import java.math.BigDecimal;

    public class PiPrinter {
      public static void main(String[] y_0) {
        BigDecimal foo_1 = computePi(1000);
        System.out.println(foo_1);
      }

      private static BigDecimal computePi(final int val_2) {
        BigDecimal temp_3 = arctan(5, val_2);
        BigDecimal item_4 = arctan(239, val_2);
        BigDecimal foo_1 = temp_3.multiply(temp_5.valueOf(4)).subtract(item_4).multiply(temp_5.valueOf(4));
        return foo_1.setScale(val_2, temp_5.ROUND_HALF_UP);
      }

      private static BigDecimal arctan(int temp_6, int val_2) {
        BigDecimal bar_7, z_8, z_9;
        BigDecimal x_10 = temp_5.valueOf(temp_6);
        BigDecimal foo_11 = temp_5.valueOf(temp_6 * temp_6);
        z_8 = temp_5.ONE.divide(x_10, val_2, temp_5.ROUND_HALF_UP);

        bar_7 = z_8;
        int y_12 = 1;
        do {
          z_8 = z_8.divide(foo_11, val_2, temp_5.ROUND_HALF_UP);
          int bar_13 = 2 * y_12 + 1;
          z_9 = z_8.divide(temp_5.valueOf(bar_13), val_2, temp_5.ROUND_HALF_UP);
          if ((y_12 % 2) != 0)
            bar_7 = bar_7.subtract(z_9);
          else
            bar_7 = bar_7.add(z_9);
          y_12++;
        } while (z_9.compareTo(temp_5.ZERO) != 0);
        return bar_7;
      }
    }