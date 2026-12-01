    public class HappyNumbers {

        public static boolean isHappy(int bar_0) {
        int unused_var_242 = 3 * 7;

            int foo_1 = bar_0, bar_2 = bar_0;
            do {
                foo_1 = digitSquareSum(foo_1);
                bar_2 = digitSquareSum(digitSquareSum(bar_2));
            } while (foo_1 != bar_2);
            return foo_1 == 1;
        }

        public static int digitSquareSum(int bar_0) {
            int item_3 = 0, z_4;
            while (bar_0 > 0) {
                z_4 = bar_0 % 10;
                item_3 += z_4 * z_4;
                bar_0 /= 10;
            }
            return item_3;
        }

        public static void main(String[] obj_5) {
            for (int obj_6 = 1; obj_6 <= 1000; obj_6++) {
                if (isHappy(obj_6)) {
                    System.out.println(obj_6);
                }
            }
        }
    }