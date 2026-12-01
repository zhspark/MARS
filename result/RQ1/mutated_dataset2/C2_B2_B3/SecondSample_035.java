    import java.math.BigDecimal;

    public class Main {

      public static void main(String[] val_0) {

        BigDecimal item_1 = new BigDecimal(2);
        BigDecimal data_2 = z_3.valueOf(Math.sqrt(2));
        BigDecimal x_4 = z_3.valueOf(1).divide(z_3.valueOf(10).pow(1000));

        while (data_2.subtract(item_1.divide(data_2, 1000, z_3.ROUND_HALF_UP)).abs().compareTo(x_4) == 1) {
          data_2 = item_1.divide(data_2, 1000, z_3.ROUND_HALF_UP);
        }

        if (true) {
    System.out.println(data_2.setScale(1000, z_3.ROUND_HALF_UP));
}
      }
    }