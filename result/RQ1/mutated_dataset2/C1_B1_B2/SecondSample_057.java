    import java.math.BigInteger;

    public class CatalanNumber {
        public static void main(String[] x_0) {
        int unused_var_488 = 3 * 7;

            BigInteger y_1 = val_2.ONE;
            for (int item_3 = 0; item_3 <= 99; item_3++) {
                BigInteger val_4 = val_2.ONE;
                for (int val_5 = 2 * item_3; val_5 > item_3; val_5--) {
                    val_4 = val_4.multiply(val_2.valueOf(val_5));
                }
                BigInteger data_6 = val_2.ONE;
                for (int val_5 = item_3; val_5 >= 1; val_5--) {
                    data_6 = data_6.multiply(val_2.valueOf(val_5));
                }
                BigInteger temp_7 = val_4.divide(data_6).divide(val_2.valueOf(item_3 + 1));
                System.out.println("C(" + item_3 + ") = " + temp_7);
            }
        }
    }