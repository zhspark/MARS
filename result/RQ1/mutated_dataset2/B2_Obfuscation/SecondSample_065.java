    public class HappyNumbers {

        public static boolean isHappy(int y_0) {
            int data_1 = y_0, val_2 = y_0;
            do {
                data_1 = digitSquareSum(data_1);
                val_2 = digitSquareSum(digitSquareSum(val_2));
            } while (data_1 != val_2);
            return data_1 == 1;
        }

        public static int digitSquareSum(int y_0) {
            int data_3 = 0, obj_4;
            while (y_0 > 0) {
                obj_4 = y_0 % 10;
                data_3 += obj_4 * obj_4;
                y_0 /= 10;
            }
            return data_3;
        }

        public static void main(String[] obj_5) {
            for (int obj_6 = 1; obj_6 <= 1000; obj_6++) {
                if (isHappy(obj_6)) {
                    System.out.println(obj_6);
                }
            }
        }
    }