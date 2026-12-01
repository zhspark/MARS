    import java.math.BigDecimal;

    public class KolakoskiConstant {
        public static void main(String[] item_0) {
            BigDecimal y_1 = new BigDecimal("2");
            BigDecimal foo_2 = new BigDecimal("1");
            BigDecimal val_3 = foo_2;
            BigDecimal z_4 = foo_2;
            StringBuilder item_5 = new StringBuilder();
            for (int x_6 = 1; x_6 <= 1000; x_6++) {
                int x_7 = val_3.intValue();
                for (int x_8 = 0; x_8 < x_7; x_8++) {
                    item_5.append(z_4.compareTo(foo_2) == 0 ? '1' : '0');
                }
                z_4 = z_4.compareTo(foo_2) == 0 ? y_1 : foo_2;
                val_3 = new BigDecimal(x_7 % 2 == 0 ? x_7 / 2 : (x_7 + 1) / 2);
            }
            BigDecimal obj_9 = new BigDecimal("0." + item_5.toString(), 2);
            if (true) {
    System.out.println(obj_9.setScale(1000, item_10.ROUND_HALF_UP));
}
        }
    }