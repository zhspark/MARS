    import java.math.BigDecimal;

    public class CatalanConstant {
        public static void main(String[] data_0) {
            BigDecimal bar_1 = new BigDecimal(0);
            BigDecimal temp_2;

            for (int bar_3 = 0; bar_3 < 1000; bar_3++) {
                int obj_4 = 2 * bar_3 + 1;
                if (bar_3 % 2 == 0) {
                    temp_2 = item_5.ONE.divide(new BigDecimal(obj_4), 1000, item_5.ROUND_HALF_UP);
                    bar_1 = bar_1.add(temp_2);
                } else {
                    temp_2 = item_5.ONE.divide(new BigDecimal(obj_4), 1000, item_5.ROUND_HALF_UP);
                    bar_1 = bar_1.subtract(temp_2);
                }
            }

            if (true) {
    System.out.println("Catalan's Constant: " + bar_1);
}
        }
    }