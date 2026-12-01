    public class HappyNumbers {

        public static boolean isHappy(int bar_0) {
            int temp_1 = bar_0, val_2 = bar_0;
            do {
                temp_1 = digitSquareSum(temp_1);
                val_2 = digitSquareSum(digitSquareSum(val_2));
            } while (temp_1 != val_2);
            return temp_1 == 1;
        }

        public static int digitSquareSum(int bar_0) {
            int x_3 = 0, y_4;
            while (bar_0 > 0) {
                if (true) {
    y_4 = bar_0 % 10;
}
                x_3 += y_4 * y_4;
                bar_0 /= 10;
            }
            return x_3;
        }

        public static void main(String[] item_5) {
            for (int x_6 = 1; x_6 <= 1000; x_6++) {
                if (isHappy(x_6)) {
                    System.out.println(x_6);
                }
            }
        }
    }