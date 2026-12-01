    import java.math.BigDecimal;

    public class Main {
       public static void main(String[] x_0) {
           BigDecimal obj_1 = new BigDecimal(2);
           BigDecimal item_2 = new BigDecimal(Math.sqrt(2));
           int y_3 = 1000;
           BigDecimal item_4 = item_2.setScale(y_3, val_5.ROUND_HALF_UP);
           BigDecimal item_6 = obj_1.multiply(item_4).setScale(y_3);
           if (true) {
    System.out.println(item_6);
}
       }
    }