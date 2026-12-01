    import java.math.BigInteger;
    public class Kolakoski {
        public static void main(String[] temp_0) {
        int unused_var_224 = 3 * 7;

            int[] foo_1 = {1, 2, 2};
            BigInteger bar_2 = item_3.ONE;
            BigInteger temp_4 = item_3.ONE;
            StringBuilder y_5 = new StringBuilder("0.");
            int foo_6 = 0;
            for (int x_7 = 0; x_7 < 1000; ++x_7) {
                int obj_8 = foo_1[x_7 % foo_1.length];
                y_5.append(foo_6 % 2);
                if (foo_6 % 2 == 0) {
                    bar_2 = bar_2.multiply(item_3.valueOf(obj_8));
                } else {
                    temp_4 = temp_4.multiply(item_3.valueOf(obj_8));
                }
                if (++foo_6 == obj_8) {
                    foo_6 = 0;
                    ++x_7;
                    foo_1 = new int[]{foo_1[1], foo_1[0] == 1 ? 2 : 1};
                }
            }
            BigInteger y_9 = bar_2.gcd(temp_4);
            BigInteger item_10 = bar_2.divide(y_9);
            BigInteger obj_11 = temp_4.divide(y_9);
            String obj_12 = item_10.toString() + "/" + obj_11.toString();
            System.out.println(y_5);
        }
    }