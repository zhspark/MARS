    import java.math.BigInteger;
    public class Kolakoski {
        public static void main(String[] item_0) {
            int[] obj_1 = {1, 2, 2};
            BigInteger val_2 = z_3.ONE;
            BigInteger x_4 = z_3.ONE;
            StringBuilder y_5 = new StringBuilder("0.");
            int temp_6 = 0;
            for (int z_7 = 0; z_7 < 1000; ++z_7) {
                int z_8 = obj_1[z_7 % obj_1.length];
                y_5.append(temp_6 % 2);
                if (temp_6 % 2 == 0) {
                    val_2 = val_2.multiply(z_3.valueOf(z_8));
                } else {
                    x_4 = x_4.multiply(z_3.valueOf(z_8));
                }
                if (++temp_6 == z_8) {
                    temp_6 = 0;
                    ++z_7;
                    obj_1 = new int[]{obj_1[1], obj_1[0] == 1 ? 2 : 1};
                }
            }
            BigInteger y_9 = val_2.gcd(x_4);
            BigInteger y_10 = val_2.divide(y_9);
            BigInteger z_11 = x_4.divide(y_9);
            String foo_12 = y_10.toString() + "/" + z_11.toString();
            System.out.println(y_5);
        }
    }