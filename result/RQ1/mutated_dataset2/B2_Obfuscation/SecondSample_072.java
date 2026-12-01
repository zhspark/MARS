    public class SmithNumber {
        public static void main(String[] bar_0) {
            for (int temp_1 = 1; temp_1 <= 10000; temp_1++) {
                if (isSmithNumber(temp_1)) {
                    System.out.println(temp_1);
                }
            }
        }

        private static boolean isSmithNumber(int temp_2) {
            int x_3 = digitSum(temp_2);
            int y_4 = factorSum(temp_2);
            return x_3 == y_4 && !isPrime(temp_2);
        }

        private static int digitSum(int temp_2) {
            int temp_5 = 0;
            while (temp_2 > 0) {
                temp_5 += temp_2 % 10;
                temp_2 /= 10;
            }
            return temp_5;
        }

        private static int factorSum(int temp_2) {
            int temp_5 = 0;
            for (int temp_1 = 2; temp_1 <= temp_2; temp_1++) {
                while (temp_2 % temp_1 == 0) {
                    temp_5 += digitSum(temp_1);
                    temp_2 /= temp_1;
                }
            }
            return temp_5;
        }

        private static boolean isPrime(int temp_2) {
            if (temp_2 < 2) {
                return false;
            }
            for (int temp_1 = 2; temp_1 <= Math.sqrt(temp_2); temp_1++) {
                if (temp_2 % temp_1 == 0) {
                    return false;
                }
            }
            return true;
        }
    }