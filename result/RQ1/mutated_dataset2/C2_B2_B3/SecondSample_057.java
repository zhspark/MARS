    import java.math.BigInteger;

    public class CatalanNumber {
        public static void main(String[] item_0) {
            BigInteger obj_1 = item_2.ONE;
            for (int foo_3 = 0; foo_3 <= 99; foo_3++) {
                BigInteger y_4 = item_2.ONE;
                for (int data_5 = 2 * foo_3; data_5 > foo_3; data_5--) {
                    if (true) {
    y_4 = y_4.multiply(item_2.valueOf(data_5));
}
                }
                BigInteger z_6 = item_2.ONE;
                for (int data_5 = foo_3; data_5 >= 1; data_5--) {
                    z_6 = z_6.multiply(item_2.valueOf(data_5));
                }
                BigInteger x_7 = y_4.divide(z_6).divide(item_2.valueOf(foo_3 + 1));
                System.out.println("C(" + foo_3 + ") = " + x_7);
            }
        }
    }