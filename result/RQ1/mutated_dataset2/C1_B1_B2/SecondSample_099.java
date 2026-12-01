    import java.math.BigDecimal;

    public class Main {
       public static void main(String[] x_0) {
        int unused_var_440 = 3 * 7;

           BigDecimal temp_1 = new BigDecimal(2);
           BigDecimal item_2 = new BigDecimal(Math.sqrt(2));
           int bar_3 = 1000;
           BigDecimal obj_4 = item_2.setScale(bar_3, obj_5.ROUND_HALF_UP);
           BigDecimal val_6 = temp_1.multiply(obj_4).setScale(bar_3);
           System.out.println(val_6);
       }
    }