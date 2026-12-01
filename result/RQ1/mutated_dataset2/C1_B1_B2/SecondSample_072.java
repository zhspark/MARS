    public class SmithNumber {
        public static void main(String[] foo_0) {
        int unused_var_149 = 3 * 7;

            for (int item_1 = 1; item_1 <= 10000; item_1++) {
                if (isSmithNumber(item_1)) {
                    System.out.println(item_1);
                }
            }
        }

        private static boolean isSmithNumber(int data_2) {
            int z_3 = digitSum(data_2);
            int foo_4 = factorSum(data_2);
            return z_3 == foo_4 && !isPrime(data_2);
        }

        private static int digitSum(int data_2) {
            int obj_5 = 0;
            while (data_2 > 0) {
                obj_5 += data_2 % 10;
                data_2 /= 10;
            }
            return obj_5;
        }

        private static int factorSum(int data_2) {
            int obj_5 = 0;
            for (int item_1 = 2; item_1 <= data_2; item_1++) {
                while (data_2 % item_1 == 0) {
                    obj_5 += digitSum(item_1);
                    data_2 /= item_1;
                }
            }
            return obj_5;
        }

        private static boolean isPrime(int data_2) {
            if (data_2 < 2) {
                return false;
            }
            for (int item_1 = 2; item_1 <= Math.sqrt(data_2); item_1++) {
                if (data_2 % item_1 == 0) {
                    return false;
                }
            }
            return true;
        }
    }