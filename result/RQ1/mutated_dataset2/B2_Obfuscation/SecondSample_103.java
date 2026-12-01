    import java.math.BigDecimal;

    public class Main {
        public static void main(String[] obj_0) {
            BigDecimal bar_1 = val_2.ONE;
            BigDecimal x_3 = val_2.ONE;

            for(int data_4 = 1; data_4 <= 1000; data_4++) {
                x_3 = x_3.multiply(val_2.valueOf(data_4));
                bar_1 = bar_1.add(val_2.ONE.divide(x_3, 1000, val_2.ROUND_HALF_UP));
            }

            System.out.println(bar_1);
        }
    }