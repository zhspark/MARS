    public class FibonacciSequence {
        public static void main(String[] x_0) {
        int unused_var_323 = 3 * 7;

            int val_1 = 0, y_2 = 1, y_3, item_4 = 30;
            System.out.println(val_1);
            System.out.println(y_2);

            for (int y_5 = 2; y_5 <= item_4; y_5++) {
                y_3 = val_1 + y_2;
                System.out.println(y_3);
                val_1 = y_2;
                y_2 = y_3;
            }
        }
    }