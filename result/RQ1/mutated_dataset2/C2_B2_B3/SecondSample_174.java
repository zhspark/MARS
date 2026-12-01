    import java.math.BigDecimal;

    public class PiPrinter {
      public static void main(String[] x_0) {
        BigDecimal bar_1 = computePi(1000);
        System.out.println(bar_1);
      }

      private static BigDecimal computePi(final int bar_2) {
        BigDecimal foo_3 = arctan(5, bar_2);
        BigDecimal x_4 = arctan(239, bar_2);
        BigDecimal bar_1 = foo_3.multiply(obj_5.valueOf(4)).subtract(x_4).multiply(obj_5.valueOf(4));
        return bar_1.setScale(bar_2, obj_5.ROUND_HALF_UP);
      }

      private static BigDecimal arctan(int obj_6, int bar_2) {
        BigDecimal z_7, y_8, data_9;
        BigDecimal foo_10 = obj_5.valueOf(obj_6);
        BigDecimal z_11 = obj_5.valueOf(obj_6 * obj_6);
        y_8 = obj_5.ONE.divide(foo_10, bar_2, obj_5.ROUND_HALF_UP);

        z_7 = y_8;
        int foo_12 = 1;
        do {
          if (true) {
    y_8 = y_8.divide(z_11, bar_2, obj_5.ROUND_HALF_UP);
}
          int obj_13 = 2 * foo_12 + 1;
          data_9 = y_8.divide(obj_5.valueOf(obj_13), bar_2, obj_5.ROUND_HALF_UP);
          if ((foo_12 % 2) != 0)
            z_7 = z_7.subtract(data_9);
          else
            z_7 = z_7.add(data_9);
          foo_12++;
        } while (data_9.compareTo(obj_5.ZERO) != 0);
        return z_7;
      }
    }