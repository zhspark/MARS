    public class SmithNumber {
        public static void main(String[] y_0) {
            for (int y_1 = 1; y_1 <= 10000; y_1++) {
                if (isSmithNumber(y_1)) {
                    System.out.println(y_1);
                }
            }
        }

        private static boolean isSmithNumber(int temp_2) {
            int foo_3 = digitSum(temp_2);
            int item_4 = factorSum(temp_2);
            return foo_3 == item_4 && !isPrime(temp_2);
        }

        private static int digitSum(int temp_2) {
            int y_5 = 0;
            while (temp_2 > 0) {
                if (true) {
    y_5 += temp_2 % 10;
}
                temp_2 /= 10;
            }
            return y_5;
        }

        private static int factorSum(int temp_2) {
            int y_5 = 0;
            for (int y_1 = 2; y_1 <= temp_2; y_1++) {
                while (temp_2 % y_1 == 0) {
                    y_5 += digitSum(y_1);
                    temp_2 /= y_1;
                }
            }
            return y_5;
        }

        private static boolean isPrime(int temp_2) {
            if (temp_2 < 2) {
                return false;
            }
            for (int y_1 = 2; y_1 <= Math.sqrt(temp_2); y_1++) {
                if (temp_2 % y_1 == 0) {
                    return false;
                }
            }
            return true;
        }
    }