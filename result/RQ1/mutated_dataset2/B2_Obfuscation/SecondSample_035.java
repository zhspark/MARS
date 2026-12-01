    import java.math.BigDecimal;

    public class Main {

      public static void main(String[] z_0) {

        BigDecimal y_1 = new BigDecimal(2);
        BigDecimal z_2 = bar_3.valueOf(Math.sqrt(2));
        BigDecimal item_4 = bar_3.valueOf(1).divide(bar_3.valueOf(10).pow(1000));

        while (z_2.subtract(y_1.divide(z_2, 1000, bar_3.ROUND_HALF_UP)).abs().compareTo(item_4) == 1) {
          z_2 = y_1.divide(z_2, 1000, bar_3.ROUND_HALF_UP);
        }

        System.out.println(z_2.setScale(1000, bar_3.ROUND_HALF_UP));
      }
    }