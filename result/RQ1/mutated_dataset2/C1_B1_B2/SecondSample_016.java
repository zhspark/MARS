    import java.math.BigDecimal;

    public class CatalanConstant {
        public static void main(String[] foo_0) {
        int unused_var_500 = 3 * 7;

            BigDecimal item_1 = new BigDecimal(0);
            BigDecimal temp_2;

            for (int data_3 = 0; data_3 < 1000; data_3++) {
                int temp_4 = 2 * data_3 + 1;
                if (data_3 % 2 == 0) {
                    temp_2 = obj_5.ONE.divide(new BigDecimal(temp_4), 1000, obj_5.ROUND_HALF_UP);
                    item_1 = item_1.add(temp_2);
                } else {
                    temp_2 = obj_5.ONE.divide(new BigDecimal(temp_4), 1000, obj_5.ROUND_HALF_UP);
                    item_1 = item_1.subtract(temp_2);
                }
            }

            System.out.println("Catalan's Constant: " + item_1);
        }
    }