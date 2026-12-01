    import java.math.BigInteger;
    public class Kolakoski {
        public static void main(String[] val_0) {
            int[] obj_1 = {1, 2, 2};
            BigInteger bar_2 = foo_3.ONE;
            BigInteger obj_4 = foo_3.ONE;
            StringBuilder x_5 = new StringBuilder("0.");
            int z_6 = 0;
            for (int foo_7 = 0; foo_7 < 1000; ++foo_7) {
                int val_8 = obj_1[foo_7 % obj_1.length];
                x_5.append(z_6 % 2);
                if (z_6 % 2 == 0) {
                    bar_2 = bar_2.multiply(foo_3.valueOf(val_8));
                } else {
                    if (true) {
    obj_4 = obj_4.multiply(foo_3.valueOf(val_8));
}
                }
                if (++z_6 == val_8) {
                    z_6 = 0;
                    ++foo_7;
                    obj_1 = new int[]{obj_1[1], obj_1[0] == 1 ? 2 : 1};
                }
            }
            BigInteger foo_9 = bar_2.gcd(obj_4);
            BigInteger z_10 = bar_2.divide(foo_9);
            BigInteger bar_11 = obj_4.divide(foo_9);
            String data_12 = z_10.toString() + "/" + bar_11.toString();
            System.out.println(x_5);
        }
    }