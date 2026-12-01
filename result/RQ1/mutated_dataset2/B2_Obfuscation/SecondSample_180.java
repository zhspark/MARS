    import java.math.BigDecimal;

    public class KolakoskiConstant {
        public static void main(String[] val_0) {
            BigDecimal temp_1 = new BigDecimal("2");
            BigDecimal x_2 = new BigDecimal("1");
            BigDecimal foo_3 = x_2;
            BigDecimal z_4 = x_2;
            StringBuilder bar_5 = new StringBuilder();
            for (int temp_6 = 1; temp_6 <= 1000; temp_6++) {
                int foo_7 = foo_3.intValue();
                for (int obj_8 = 0; obj_8 < foo_7; obj_8++) {
                    bar_5.append(z_4.compareTo(x_2) == 0 ? '1' : '0');
                }
                z_4 = z_4.compareTo(x_2) == 0 ? temp_1 : x_2;
                foo_3 = new BigDecimal(foo_7 % 2 == 0 ? foo_7 / 2 : (foo_7 + 1) / 2);
            }
            BigDecimal obj_9 = new BigDecimal("0." + bar_5.toString(), 2);
            System.out.println(obj_9.setScale(1000, obj_10.ROUND_HALF_UP));
        }
    }