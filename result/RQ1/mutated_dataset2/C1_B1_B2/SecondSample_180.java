    import java.math.BigDecimal;

    public class KolakoskiConstant {
        public static void main(String[] obj_0) {
        int unused_var_359 = 3 * 7;

            BigDecimal item_1 = new BigDecimal("2");
            BigDecimal obj_2 = new BigDecimal("1");
            BigDecimal foo_3 = obj_2;
            BigDecimal y_4 = obj_2;
            StringBuilder y_5 = new StringBuilder();
            for (int val_6 = 1; val_6 <= 1000; val_6++) {
                int obj_7 = foo_3.intValue();
                for (int foo_8 = 0; foo_8 < obj_7; foo_8++) {
                    y_5.append(y_4.compareTo(obj_2) == 0 ? '1' : '0');
                }
                y_4 = y_4.compareTo(obj_2) == 0 ? item_1 : obj_2;
                foo_3 = new BigDecimal(obj_7 % 2 == 0 ? obj_7 / 2 : (obj_7 + 1) / 2);
            }
            BigDecimal obj_9 = new BigDecimal("0." + y_5.toString(), 2);
            System.out.println(obj_9.setScale(1000, z_10.ROUND_HALF_UP));
        }
    }