    import java.math.BigDecimal;

    public class Main {
       public static void main(String[] bar_0) {
           BigDecimal foo_1 = new BigDecimal(2);
           BigDecimal bar_2 = new BigDecimal(Math.sqrt(2));
           int z_3 = 1000;
           BigDecimal data_4 = bar_2.setScale(z_3, y_5.ROUND_HALF_UP);
           BigDecimal val_6 = foo_1.multiply(data_4).setScale(z_3);
           System.out.println(val_6);
       }
    }