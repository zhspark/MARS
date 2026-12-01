    import java.math.BigInteger;

    public class CatalanNumber {
        public static void main(String[] temp_0) {
            BigInteger obj_1 = y_2.ONE;
            for (int bar_3 = 0; bar_3 <= 99; bar_3++) {
                BigInteger x_4 = y_2.ONE;
                for (int item_5 = 2 * bar_3; item_5 > bar_3; item_5--) {
                    x_4 = x_4.multiply(y_2.valueOf(item_5));
                }
                BigInteger x_6 = y_2.ONE;
                for (int item_5 = bar_3; item_5 >= 1; item_5--) {
                    x_6 = x_6.multiply(y_2.valueOf(item_5));
                }
                BigInteger item_7 = x_4.divide(x_6).divide(y_2.valueOf(bar_3 + 1));
                System.out.println("C(" + bar_3 + ") = " + item_7);
            }
        }
    }