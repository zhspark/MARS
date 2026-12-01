    import java.math.BigDecimal;

    public class CatalanConstant {
        public static void main(String[] data_0) {
            BigDecimal temp_1 = new BigDecimal(0);
            BigDecimal bar_2;

            for (int obj_3 = 0; obj_3 < 1000; obj_3++) {
                int x_4 = 2 * obj_3 + 1;
                if (obj_3 % 2 == 0) {
                    bar_2 = obj_5.ONE.divide(new BigDecimal(x_4), 1000, obj_5.ROUND_HALF_UP);
                    temp_1 = temp_1.add(bar_2);
                } else {
                    bar_2 = obj_5.ONE.divide(new BigDecimal(x_4), 1000, obj_5.ROUND_HALF_UP);
                    temp_1 = temp_1.subtract(bar_2);
                }
            }

            System.out.println("Catalan's Constant: " + temp_1);
        }
    }